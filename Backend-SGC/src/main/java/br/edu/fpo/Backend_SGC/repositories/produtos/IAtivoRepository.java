package br.edu.fpo.Backend_SGC.repositories.produtos;

import br.edu.fpo.Backend_SGC.entities.produtos.AtivoEntity;
import br.edu.fpo.Backend_SGC.enums.AssetStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IAtivoRepository extends JpaRepository<AtivoEntity, Long> {
    Optional<AtivoEntity> findByPatrimonyTag(String patrimonyTag);
    List<AtivoEntity> findBySectorId(Long sectorId);
    long countByStatus(AssetStatus status);
}
