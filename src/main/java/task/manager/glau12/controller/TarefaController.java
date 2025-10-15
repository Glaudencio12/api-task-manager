package task.manager.glau12.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import task.manager.glau12.dto.request.TarefaRequestDTO;
import task.manager.glau12.dto.response.TarefaResponseDTO;
import task.manager.glau12.model.enums.Prioridade;
import task.manager.glau12.service.TarefaService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    @PostMapping(
            value = "/novo",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE},
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE}
    )
    public ResponseEntity<TarefaResponseDTO> criarTarefa(@RequestBody TarefaRequestDTO tarefaRequest) {
        TarefaResponseDTO tarefaResponse = service.criarTarefa(tarefaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefaResponse);
    }

    @GetMapping(
            value = "/filtro1",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE}
    )
    public ResponseEntity<List<TarefaResponseDTO>> buscarTarefasPorPrioridade(@RequestParam("prioridade") Prioridade prioridade) {
        List<TarefaResponseDTO> tarefasResponse = service.buscarTarefasPorPrioridade(prioridade);
        return ResponseEntity.ok(tarefasResponse);
    }

    @GetMapping(
            value = "/filtro2",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE}
    )
    public ResponseEntity<List<TarefaResponseDTO>> buscarTarefasPorConcluida(@RequestParam("concluida") boolean concluida) {
        List<TarefaResponseDTO> tarefasResponse = service.buscarTarefasPorConcluida(concluida);
        return ResponseEntity.ok(tarefasResponse);
    }

    @PatchMapping(
            value = "/atualizar/{id}",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE},
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE}
    )
    public ResponseEntity<TarefaResponseDTO> atualizarTarefa(@PathVariable("id") Long id, @RequestBody Map<String, Object> campos) {
        TarefaResponseDTO tarefaResponse = service.atualizarTarefa(id, campos);
        return ResponseEntity.ok(tarefaResponse);
    }

    @DeleteMapping("/excluir")
    public ResponseEntity<Void> excluirProjeto(@RequestParam("id") Long id) {
        service.excluirTarefa(id);
        return ResponseEntity.noContent().build();
    }
}
