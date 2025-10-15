package task.manager.glau12.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import task.manager.glau12.dto.request.ProjetoRequestDTO;
import task.manager.glau12.dto.response.ProjetoResponseDTO;
import task.manager.glau12.dto.response.TarefaResponseDTO;
import task.manager.glau12.model.enums.Status;
import task.manager.glau12.service.ProjetoService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {
    private final ProjetoService projetoService;

    public ProjetoController(ProjetoService projetoService) {
        this.projetoService = projetoService;
    }

    @PostMapping(
            value = "/novo",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE},
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE}
    )
    public ResponseEntity<ProjetoResponseDTO> criarProjeto(@RequestBody @Valid ProjetoRequestDTO projetoRequest) {
        ProjetoResponseDTO projetoResponse = projetoService.criarProjeto(projetoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(projetoResponse);
    }

    @GetMapping(
            value = "/{id}",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE}
    )
    public ResponseEntity<ProjetoResponseDTO> buscarProjetoPorId(@PathVariable("id") Long id) {
        ProjetoResponseDTO projetoResponse = projetoService.buscarProjetoPorId(id);
        return ResponseEntity.ok(projetoResponse);
    }

    @GetMapping(
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE}
    )
    public ResponseEntity<List<ProjetoResponseDTO>> buscarProjetoPorFiltros(@RequestParam("status") Status status) {
        List<ProjetoResponseDTO> projetoResponse = projetoService.buscarProjetoPorStatus(status);
        return ResponseEntity.ok(projetoResponse);
    }

    @GetMapping(
            value = "/tarefas/{id}",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE},
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE}
    )
    public ResponseEntity<List<TarefaResponseDTO>> listarTarefasDoProjeto(@PathVariable("id") Long id) {
        List<TarefaResponseDTO> tarefasProjeto = projetoService.listarTarefasDoProjeto(id);
        return ResponseEntity.ok(tarefasProjeto);
    }

    @PatchMapping(
            value = "/atualizar",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE},
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_YAML_VALUE}
    )
    public ResponseEntity<ProjetoResponseDTO> atualizarProjeto(@RequestParam("id") Long id, @RequestBody Map<String, Object> campos) {
        ProjetoResponseDTO projetoResponse = projetoService.atualizarProjeto(id, campos);
        return ResponseEntity.ok(projetoResponse);
    }

    @DeleteMapping("/excluir")
    public ResponseEntity<Void> excluirProjeto(@RequestParam("id") Long id) {
        projetoService.excluirProjeto(id);
        return ResponseEntity.noContent().build();
    }
}
