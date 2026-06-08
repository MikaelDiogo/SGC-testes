package br.edu.fpo.Backend_SGC.repositories.gestao;

import br.edu.fpo.Backend_SGC.entities.gestao.MaterialEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMaterialRepository extends JpaRepository<MaterialEntity, Long> {
}
