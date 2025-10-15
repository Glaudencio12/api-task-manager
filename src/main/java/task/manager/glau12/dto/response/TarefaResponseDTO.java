package task.manager.glau12.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import task.manager.glau12.model.enums.Prioridade;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class TarefaResponseDTO {
    private Long id;

    private String titulo;

    private String descricao;

    private Prioridade prioridade;

    private boolean concluida;

    @JsonProperty("data_criacao")
    @JsonFormat(pattern = "dd-MM-yyyy | HH:mm:ss")
    private LocalDateTime dataCriacao;

    private LocalDate prazo;

    @JsonProperty("nome_do_projeto")
    private String nomeProjeto;
}
