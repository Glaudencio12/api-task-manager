package task.manager.glau12.service;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;
import task.manager.glau12.dto.request.ProjetoRequestDTO;
import task.manager.glau12.dto.response.ProjetoResponseDTO;
import task.manager.glau12.dto.response.TarefaResponseDTO;
import task.manager.glau12.exception.BadRequestException;
import task.manager.glau12.exception.NotFoundException;
import task.manager.glau12.model.Projeto;
import task.manager.glau12.model.Tarefa;
import task.manager.glau12.model.enums.Status;
import task.manager.glau12.repository.ProjetoRepository;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

@Service
public class ProjetoService {

    private static final Logger logger = LoggerFactory.getLogger(ProjetoService.class);
    private final ProjetoRepository projetoRepository;
    private final ModelMapper mapper;

    public ProjetoService(ProjetoRepository projetoRepository, ModelMapper mapper) {
        this.projetoRepository = projetoRepository;
        this.mapper = mapper;
    }

    public ProjetoResponseDTO criarProjeto(ProjetoRequestDTO projetoRequest) {
        logger.info("Iniciando cadastro do projeto '{}'", projetoRequest.getNome());

        if (projetoRepository.findByNome(projetoRequest.getNome()) != null) {
            throw new BadRequestException("Já existe um projeto com esse nome cadastrado.");
        }

        final Projeto projeto = mapper.map(projetoRequest, Projeto.class);
        projeto.setDataInicio(LocalDate.now());
        projetoRepository.save(projeto);

        logger.info("Projeto '{}' criado com sucesso (ID: {})", projeto.getNome(), projeto.getId());
        return mapper.map(projeto, ProjetoResponseDTO.class);
    }

    public ProjetoResponseDTO buscarProjetoPorId(Long id) {
        logger.info("Buscando projeto de ID {}", id);
        final Projeto projeto = projetoRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Projeto não encontrado")
        );

        return mapper.map(projeto, ProjetoResponseDTO.class);
    }

    public List<ProjetoResponseDTO> buscarProjetoPorStatus(final Status status) {
        logger.info("Buscando projetos com status {}", status);
        final List<Projeto> projetos = projetoRepository.findByStatus(status);

        if (projetos.isEmpty()) {
            throw new NotFoundException("Nenhum projeto encontrado com o status informado.");
        }

        return projetos.stream()
                .map(projeto -> mapper.map(projeto, ProjetoResponseDTO.class))
                .toList();
    }

    public List<TarefaResponseDTO> listarTarefasDoProjeto(final Long id) {
        logger.info("Listando tarefas do projeto ID {}", id);
        final Projeto projeto = projetoRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Projeto não encontrado")
        );

        final List<Tarefa> tarefas = projetoRepository.findTarefas(projeto.getId());

        if (tarefas.isEmpty()) {
            logger.warn("Nenhuma tarefa encontrada para o projeto '{}'", projeto.getNome());
            return List.of();
        }

        return tarefas.stream()
                .map(tarefa -> mapper.map(tarefa, TarefaResponseDTO.class))
                .toList();
    }

    public ProjetoResponseDTO atualizarProjeto(Long id, Map<String, Object> campos) {
        logger.info("Atualizando o(s) campo(s) {}", campos.keySet());

        Projeto projeto = projetoRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Projeto não encontrado")
        );

        Set<String> camposPermitidos = Set.of("nome", "dataFim", "status", "descricao");
        for (String campo : campos.keySet()) {
            if (!camposPermitidos.contains(campo)) {
                throw new IllegalArgumentException("Campo " + campo + "não permitido para alteração");
            }
        }

        campos.forEach((campo, valor) -> {
            Field field = ReflectionUtils.findField(Projeto.class, campo);
            if (field != null && valor != null) {
                field.setAccessible(true);

                switch (field.getName()) {
                    case "nome", "descricao" -> {
                        if (!(valor instanceof String) || ((String) valor).isBlank()) {
                            throw new BadRequestException("Campo " + field.getName() + " deve ser uma String não vazia");
                        }
                    }

                    case "status" -> {
                        if (valor instanceof String valorStr) {
                            try {
                                valor = Status.valueOf(valorStr.trim().toUpperCase());
                            } catch (BadRequestException e) {
                                throw new BadRequestException("Campo 'status' deve conter um valor válido. Valores aceitos: " + Arrays.toString(Status.values()));
                            }
                        }
                    }

                    case "dataFim" -> {
                        if (valor instanceof String valorStr) {
                            try {
                                valor = LocalDate.parse(valorStr);
                            } catch (DateTimeParseException ex) {
                                throw new BadRequestException("Campo 'dataFim' deve estar no formato 'yyyy-MM-dd'");
                            }
                        }
                    }
                }
                ReflectionUtils.setField(field, projeto, valor);
            }
        });
        return mapper.map(projetoRepository.save(projeto), ProjetoResponseDTO.class);
    }

    public void excluirProjeto(final Long id) {
        logger.info("Excluindo projeto ID {}", id);

        final Projeto projeto = projetoRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Projeto não encontrado")
        );

        projetoRepository.delete(projeto);
        logger.info("Projeto '{}' excluído com sucesso", projeto.getNome());
    }
}
