package br.edu.fpo.Backend_SGC.repositories.shared;

import br.edu.fpo.Backend_SGC.entities.shared.PhoneEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPhoneRepository extends JpaRepository<PhoneEntity, Long> {
}
