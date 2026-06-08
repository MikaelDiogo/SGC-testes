package br.edu.fpo.Backend_SGC.repositories.gestao;

import br.edu.fpo.Backend_SGC.entities.gestao.BuildingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IBuildingRepository extends JpaRepository<BuildingEntity, Long> {
    List<BuildingEntity> findByEnterpriseId(Long enterpriseId);
}
