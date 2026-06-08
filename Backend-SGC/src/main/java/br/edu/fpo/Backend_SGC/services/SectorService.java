package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.sector.PostSectorDTO;
import br.edu.fpo.Backend_SGC.dtos.sector.SectorDTO;
import br.edu.fpo.Backend_SGC.entities.gestao.SectorEntity;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.IBuildingRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.IEnterpriseRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.ISectorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SectorService {

    private final ISectorRepository repository;
    private final IBuildingRepository buildingRepository;
    private final IEnterpriseRepository enterpriseRepository;

    @Transactional(readOnly = true)
    public List<SectorDTO> findAll() {
        return repository.findAll().stream().map(SectorDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public SectorDTO findById(Long id) {
        return SectorDTO.fromEntity(getEntity(id));
    }

    @Transactional
    public SectorDTO create(PostSectorDTO dto) {
        SectorEntity entity = SectorEntity.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
        applyRelations(entity, dto);
        return SectorDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public SectorDTO update(Long id, PostSectorDTO dto) {
        SectorEntity entity = getEntity(id);
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        applyRelations(entity, dto);
        return SectorDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Setor nao encontrado: " + id);
        }
        repository.deleteById(id);
    }

    private SectorEntity getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Setor nao encontrado: " + id));
    }

    private void applyRelations(SectorEntity entity, PostSectorDTO dto) {
        if (dto.getBuildingId() != null) {
            entity.setBuilding(buildingRepository.findById(dto.getBuildingId())
                    .orElseThrow(() -> new ResourceNotFoundException("Estrutura nao encontrada: " + dto.getBuildingId())));
        } else {
            entity.setBuilding(null);
        }
        if (dto.getEnterpriseId() != null) {
            entity.setEnterprise(enterpriseRepository.findById(dto.getEnterpriseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa nao encontrada: " + dto.getEnterpriseId())));
        }
    }
}
