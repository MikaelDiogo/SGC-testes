package br.edu.fpo.Backend_SGC.repositories.shared;

import br.edu.fpo.Backend_SGC.entities.shared.EmailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEmailRepository extends JpaRepository<EmailEntity, Long> {
}
