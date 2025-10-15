package task.manager.glau12.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import task.manager.glau12.model.enums.Prioridade;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_tarefas")
@Getter
@Setter
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    @Column(nullable = false)
    private boolean concluida;

    @Column(nullable = false)
    private LocalDateTime dataCriacao;

    @Column(nullable = false)
    private LocalDate prazo;

    @ManyToOne
    @JoinColumn(name = "projeto_id", referencedColumnName = "id")
    private Projeto projeto;
}
