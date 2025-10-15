package task.manager.glau12.service;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;
import task.manager.glau12.dto.request.TarefaRequestDTO;
import task.manager.glau12.dto.response.TarefaResponseDTO;
import task.manager.glau12.exception.BadRequestException;
import task.manager.glau12.exception.NotFoundException;
import task.manager.glau12.model.Projeto;
import task.manager.glau12.model.Tarefa;
import task.manager.glau12.model.enums.Prioridade;
import task.manager.glau12.repository.ProjetoRepository;
import task.manager.glau12.repository.TarefaRepository;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class TarefaService {

    private static final Logger logger = LoggerFactory.getLogger(TarefaService.class);
    private final TarefaRepository tarefaRepository;
    private final ModelMapper modelMapper;
    private final ProjetoRepository projetoRepository;

    public TarefaService(TarefaRepository tarefaRepository, ModelMapper modelMapper, ProjetoRepository projetoRepository) {
        this.tarefaRepository = tarefaRepository;
        this.modelMapper = modelMapper;
        this.projetoRepository = projetoRepository;
    }

    public TarefaResponseDTO criarTarefa(TarefaRequestDTO tarefaRequestDTO) {
        logger.info("Iniciando criação da tarefa '{}'", tarefaRequestDTO.getTitulo());

        final Projeto projeto = projetoRepository.findByNome(tarefaRequestDTO.getNomeProjeto());
        if (projeto == null) {
            throw new NotFoundException("Projeto não encontrado.");
        }

        final Tarefa tarefa = modelMapper.map(tarefaRequestDTO, Tarefa.class);
        tarefa.setProjeto(projeto);
        tarefa.setDataCriacao(LocalDateTime.now());

        final Tarefa tarefaSalva = tarefaRepository.save(tarefa);
        final TarefaResponseDTO resposta = modelMapper.map(tarefaSalva, TarefaResponseDTO.class);
        resposta.setNomeProjeto(projeto.getNome());

        logger.info("Tarefa '{}' criada com sucesso no projeto '{}'", tarefaSalva.getTitulo(), projeto.getNome());
        return resposta;
    }

    public List<TarefaResponseDTO> buscarTarefasPorPrioridade(Prioridade prioridade) {
        logger.info("Buscando tarefas com prioridade '{}'", prioridade);
        final List<Tarefa> tarefas = tarefaRepository.findByPrioridade(prioridade);

        if (tarefas.isEmpty()) {
            logger.warn("Nenhuma tarefa encontrada com prioridade '{}'", prioridade);
            return List.of();
        }

        return tarefas.stream()
                .map(tarefa -> modelMapper.map(tarefa, TarefaResponseDTO.class))
                .toList();
    }

    public List<TarefaResponseDTO> buscarTarefasPorConcluida(boolean concluida) {
        logger.info("Buscando tarefas com status concluída = {}", concluida);
        final List<Tarefa> tarefas = tarefaRepository.findByConcluida(concluida);

        if (tarefas.isEmpty()) {
            logger.warn("Nenhuma tarefa encontrada com status concluída = {}", concluida);
            return List.of();
        }

        return tarefas.stream()
                .map(tarefa -> modelMapper.map(tarefa, TarefaResponseDTO.class))
                .toList();
    }

    public TarefaResponseDTO atualizarTarefa(Long id, Map<String, Object> campos) {
        logger.info("Atualizando tarefa ID {} com campos: {}", id, campos.keySet());

        final Tarefa tarefa = tarefaRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Tarefa não encontrada.")
        );

        final Set<String> camposPermitidos = Set.of("titulo", "descricao", "concluida", "prazo");
        for (String campo : campos.keySet()) {
            if (!camposPermitidos.contains(campo)) {
                throw new BadRequestException("Campo '" + campo + "' não é permitido para alteração.");
            }
        }

        campos.forEach((campo, valor) -> {
            Field field = ReflectionUtils.findField(Tarefa.class, campo);
            if (field != null) {
                field.setAccessible(true);

                switch (field.getName()) {
                    case "titulo", "descricao" -> {
                        if (!(valor instanceof String) || ((String) valor).isBlank()) {
                            throw new BadRequestException("Campo " + field.getName() + " deve ser uma String não vazia");
                        }
                    }

                    case "concluida" -> {
                        if (valor instanceof String valorStr) {
                            boolean concluida = Boolean.parseBoolean(valorStr);
                            if (!concluida) {
                                throw new BadRequestException("A marcação de concluído só pode ser false ou true");
                            }
                            valor = concluida;
                        }
                    }

                    case "prazo" -> {
                        if (valor instanceof String valorStr) {
                            try {
                                valor = LocalDate.parse(valorStr);
                            } catch (DateTimeParseException ex) {
                                throw new BadRequestException("Campo 'dataFim' devem estar no formato 'yyyy-MM-dd'");
                            }
                        }
                    }
                }
                ReflectionUtils.setField(field, tarefa, valor);
            }
        });
        return modelMapper.map(tarefaRepository.save(tarefa), TarefaResponseDTO.class);
    }

    public void excluirTarefa(final Long id) {
        logger.info("Excluindo tarefa ID {}", id);

        final Tarefa tarefa = tarefaRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Tarefa não encontrada.")
        );

        tarefaRepository.delete(tarefa);
        logger.info("Tarefa '{}' excluída com sucesso", tarefa.getTitulo());
    }
}
