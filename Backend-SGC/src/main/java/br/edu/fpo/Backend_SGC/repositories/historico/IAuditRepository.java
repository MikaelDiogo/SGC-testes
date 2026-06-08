package br.edu.fpo.Backend_SGC.repositories.historico;

import br.edu.fpo.Backend_SGC.entities.historico.AuditEntity;
import br.edu.fpo.Backend_SGC.enums.AuditStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IAuditRepository extends JpaRepository<AuditEntity, Long> {
    List<AuditEntity> findByStatus(AuditStatus status);
}
