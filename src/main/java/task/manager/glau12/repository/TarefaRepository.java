package task.manager.glau12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import task.manager.glau12.model.Tarefa;
import task.manager.glau12.model.enums.Prioridade;

import java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    List<Tarefa> findByPrioridade(Prioridade prioridade);
    List<Tarefa> findByConcluida(boolean concluida);
}
