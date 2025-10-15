package task.manager.glau12.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import task.manager.glau12.model.enums.Status;

import java.time.LocalDate;

@Getter
@Setter
public class ProjetoRequestDTO {
    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 200, message = "O título deve ter no máximo 200 caracteres")
    private String nome;

    private String descricao;

    @NotNull(message = "O prazo é obrigatório")
    @Future(message = "O prazo deve ser uma data futura.")
    private LocalDate dataFim;

    private Status status;
}
