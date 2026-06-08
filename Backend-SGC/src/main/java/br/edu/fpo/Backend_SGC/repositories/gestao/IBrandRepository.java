package br.edu.fpo.Backend_SGC.repositories.gestao;

import br.edu.fpo.Backend_SGC.entities.gestao.BrandEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBrandRepository extends JpaRepository<BrandEntity, Long> {
}
