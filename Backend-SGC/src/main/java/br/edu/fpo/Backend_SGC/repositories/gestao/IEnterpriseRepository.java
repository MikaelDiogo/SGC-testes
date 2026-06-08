package br.edu.fpo.Backend_SGC.repositories.gestao;

import br.edu.fpo.Backend_SGC.entities.gestao.EnterpriseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEnterpriseRepository extends JpaRepository<EnterpriseEntity, Long> {
}
