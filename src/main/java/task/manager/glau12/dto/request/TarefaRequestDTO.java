package task.manager.glau12.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import task.manager.glau12.model.enums.Prioridade;

import java.time.LocalDate;

@Getter
@Setter
public class TarefaRequestDTO {
    @NotBlank(message = "O título é obrigatório")
    @Size(max = 200, message = "O título deve ter no máximo 200 caracteres")
    private String titulo;

    private String descricao;

    @NotNull(message = "A prioridade é obrigatória.")
    private Prioridade prioridade;

    private boolean concluida;

    @NotNull(message = "O prazo é obrigatório.")
    @FutureOrPresent(message = "O prazo deve ser uma data futura ou o dia de hoje.")
    private LocalDate prazo;

    @NotBlank(message = "O nome do projeto é obrigatório")
    private String nomeProjeto;
}
