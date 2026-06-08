package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.audit.AuditDTO;
import br.edu.fpo.Backend_SGC.dtos.audit.PostAuditDTO;
import br.edu.fpo.Backend_SGC.entities.historico.AuditEntity;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.ISectorRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.IUserRepository;
import br.edu.fpo.Backend_SGC.repositories.historico.IAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final IAuditRepository repository;
    private final IUserRepository userRepository;
    private final ISectorRepository sectorRepository;

    @Transactional(readOnly = true)
    public List<AuditDTO> findAll() {
        return repository.findAll().stream().map(AuditDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public AuditDTO findById(Long id) {
        return AuditDTO.fromEntity(getEntity(id));
    }

    @Transactional
    public AuditDTO create(PostAuditDTO dto) {
        AuditEntity entity = AuditEntity.builder()
                .title(dto.getTitle())
                .auditDate(dto.getAuditDate())
                .status(dto.getStatus())
                .notes(dto.getNotes())
                .findings(dto.getFindings())
                .build();
        applyRelations(entity, dto);
        return AuditDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public AuditDTO update(Long id, PostAuditDTO dto) {
        AuditEntity entity = getEntity(id);
        entity.setTitle(dto.getTitle());
        entity.setAuditDate(dto.getAuditDate());
        entity.setStatus(dto.getStatus());
        entity.setNotes(dto.getNotes());
        entity.setFindings(dto.getFindings());
        applyRelations(entity, dto);
        return AuditDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Auditoria nao encontrada: " + id);
        }
        repository.deleteById(id);
    }

    private AuditEntity getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Auditoria nao encontrada: " + id));
    }

    private void applyRelations(AuditEntity entity, PostAuditDTO dto) {
        if (dto.getAuditorId() != null) {
            entity.setAuditor(userRepository.findById(dto.getAuditorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Auditor nao encontrado: " + dto.getAuditorId())));
        }
        if (dto.getSectorId() != null) {
            entity.setSector(sectorRepository.findById(dto.getSectorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Setor nao encontrado: " + dto.getSectorId())));
        }
    }
}
