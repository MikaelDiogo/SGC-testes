package br.edu.fpo.Backend_SGC.repositories.gestao;

import br.edu.fpo.Backend_SGC.entities.gestao.SectorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ISectorRepository extends JpaRepository<SectorEntity, Long> {
    List<SectorEntity> findByEnterpriseId(Long enterpriseId);
}
