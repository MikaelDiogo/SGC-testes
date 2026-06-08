package br.edu.fpo.Backend_SGC.repositories.historico;

import br.edu.fpo.Backend_SGC.entities.historico.CalledEntity;
import br.edu.fpo.Backend_SGC.enums.StatusCalled;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICalledRepository extends JpaRepository<CalledEntity, Long> {
    List<CalledEntity> findByStatus(StatusCalled status);
    List<CalledEntity> findByAssigneeId(Long assigneeId);
}
