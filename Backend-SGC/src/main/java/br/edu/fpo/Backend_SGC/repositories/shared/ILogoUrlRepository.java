package br.edu.fpo.Backend_SGC.repositories.shared;

import br.edu.fpo.Backend_SGC.entities.shared.LogoUrlEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ILogoUrlRepository extends JpaRepository<LogoUrlEntity, Long> {
}
