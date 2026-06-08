package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.material.MaterialDTO;
import br.edu.fpo.Backend_SGC.dtos.material.PostMaterialDTO;
import br.edu.fpo.Backend_SGC.entities.gestao.MaterialEntity;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.IMaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final IMaterialRepository repository;

    @Transactional(readOnly = true)
    public List<MaterialDTO> findAll() {
        return repository.findAll().stream().map(MaterialDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public MaterialDTO findById(Long id) {
        return MaterialDTO.fromEntity(getEntity(id));
    }

    @Transactional
    public MaterialDTO create(PostMaterialDTO dto) {
        MaterialEntity entity = MaterialEntity.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .unit(dto.getUnit())
                .build();
        return MaterialDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public MaterialDTO update(Long id, PostMaterialDTO dto) {
        MaterialEntity entity = getEntity(id);
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setUnit(dto.getUnit());
        return MaterialDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Material nao encontrado: " + id);
        }
        repository.deleteById(id);
    }

    private MaterialEntity getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Material nao encontrado: " + id));
    }
}
