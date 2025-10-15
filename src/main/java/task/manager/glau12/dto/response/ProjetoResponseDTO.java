package task.manager.glau12.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import task.manager.glau12.model.enums.Status;

import java.time.LocalDate;

@Getter
@Setter
public class ProjetoResponseDTO {
    private Long id;

    private String nome;

    private String descricao;

    @JsonProperty("data_inicio")
    private LocalDate dataInicio;

    @JsonProperty("data_fim")
    private LocalDate dataFim;

    private Status status;
}
