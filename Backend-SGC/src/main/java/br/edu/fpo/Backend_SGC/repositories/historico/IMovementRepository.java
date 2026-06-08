package br.edu.fpo.Backend_SGC.repositories.historico;

import br.edu.fpo.Backend_SGC.entities.historico.MovementEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IMovementRepository extends JpaRepository<MovementEntity, Long> {
    List<MovementEntity> findByAssetIdOrderByMovementDateDesc(Long assetId);
}
