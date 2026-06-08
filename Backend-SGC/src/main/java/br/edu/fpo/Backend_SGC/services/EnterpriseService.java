package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.enterprise.EnterpriseDTO;
import br.edu.fpo.Backend_SGC.dtos.enterprise.PostEnterpriseDTO;
import br.edu.fpo.Backend_SGC.entities.gestao.EnterpriseEntity;
import br.edu.fpo.Backend_SGC.entities.shared.EmailEntity;
import br.edu.fpo.Backend_SGC.entities.shared.LogoUrlEntity;
import br.edu.fpo.Backend_SGC.entities.shared.PhoneEntity;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.IEnterpriseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnterpriseService {

    private final IEnterpriseRepository repository;

    @Transactional(readOnly = true)
    public List<EnterpriseDTO> findAll() {
        return repository.findAll().stream().map(EnterpriseDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public EnterpriseDTO findById(Long id) {
        return EnterpriseDTO.fromEntity(getEntity(id));
    }

    @Transactional
    public EnterpriseDTO create(PostEnterpriseDTO dto) {
        EnterpriseEntity entity = EnterpriseEntity.builder()
                .name(dto.getName())
                .cnpj(dto.getCnpj())
                .address(dto.getAddress())
                .build();
        applyContacts(entity, dto);
        return EnterpriseDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public EnterpriseDTO update(Long id, PostEnterpriseDTO dto) {
        EnterpriseEntity entity = getEntity(id);
        entity.setName(dto.getName());
        entity.setCnpj(dto.getCnpj());
        entity.setAddress(dto.getAddress());
        entity.getPhones().clear();
        entity.getEmails().clear();
        entity.getLogos().clear();
        applyContacts(entity, dto);
        return EnterpriseDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Empresa nao encontrada: " + id);
        }
        repository.deleteById(id);
    }

    private EnterpriseEntity getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa nao encontrada: " + id));
    }

    private void applyContacts(EnterpriseEntity entity, PostEnterpriseDTO dto) {
        if (dto.getPhones() != null) {
            dto.getPhones().forEach(p -> entity.getPhones().add(PhoneEntity.builder()
                    .number(p.getValue()).type(p.getType()).enterprise(entity).build()));
        }
        if (dto.getEmails() != null) {
            dto.getEmails().forEach(e -> entity.getEmails().add(EmailEntity.builder()
                    .address(e.getValue()).type(e.getType()).enterprise(entity).build()));
        }
        if (dto.getLogos() != null) {
            dto.getLogos().forEach(url -> entity.getLogos().add(LogoUrlEntity.builder()
                    .url(url).enterprise(entity).build()));
        }
    }
}
