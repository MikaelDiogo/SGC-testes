package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.building.BuildingDTO;
import br.edu.fpo.Backend_SGC.dtos.building.PostBuildingDTO;
import br.edu.fpo.Backend_SGC.entities.gestao.BuildingEntity;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.IBuildingRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.IEnterpriseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BuildingService {

    private final IBuildingRepository repository;
    private final IEnterpriseRepository enterpriseRepository;

    @Transactional(readOnly = true)
    public List<BuildingDTO> findAll() {
        return repository.findAll().stream().map(BuildingDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public BuildingDTO findById(Long id) {
        return BuildingDTO.fromEntity(getEntity(id));
    }

    @Transactional
    public BuildingDTO create(PostBuildingDTO dto) {
        BuildingEntity entity = BuildingEntity.builder()
                .name(dto.getName())
                .type(dto.getType())
                .description(dto.getDescription())
                .build();
        applyRelations(entity, dto);
        return BuildingDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public BuildingDTO update(Long id, PostBuildingDTO dto) {
        BuildingEntity entity = getEntity(id);
        entity.setName(dto.getName());
        entity.setType(dto.getType());
        entity.setDescription(dto.getDescription());
        applyRelations(entity, dto);
        return BuildingDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Estrutura fisica nao encontrada: " + id);
        }
        repository.deleteById(id);
    }

    private BuildingEntity getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estrutura fisica nao encontrada: " + id));
    }

    private void applyRelations(BuildingEntity entity, PostBuildingDTO dto) {
        if (dto.getParentId() != null) {
            entity.setParent(getEntity(dto.getParentId()));
        } else {
            entity.setParent(null);
        }
        if (dto.getEnterpriseId() != null) {
            entity.setEnterprise(enterpriseRepository.findById(dto.getEnterpriseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa nao encontrada: " + dto.getEnterpriseId())));
        }
    }
}
