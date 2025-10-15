package task.manager.glau12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import task.manager.glau12.model.Projeto;
import task.manager.glau12.model.Tarefa;
import task.manager.glau12.model.enums.Status;

import java.util.List;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
    List<Projeto> findByStatus(Status status);
    Projeto findByNome(String nome);
    @Query("SELECT p.tarefas FROM Projeto p WHERE p.id = :id ")
    List<Tarefa> findTarefas(@Param("id") Long id);
}
