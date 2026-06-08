package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.brand.BrandDTO;
import br.edu.fpo.Backend_SGC.dtos.brand.PostBrandDTO;
import br.edu.fpo.Backend_SGC.entities.gestao.BrandEntity;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.IBrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandService {

    private final IBrandRepository repository;

    @Transactional(readOnly = true)
    public List<BrandDTO> findAll() {
        return repository.findAll().stream().map(BrandDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public BrandDTO findById(Long id) {
        return BrandDTO.fromEntity(getEntity(id));
    }

    @Transactional
    public BrandDTO create(PostBrandDTO dto) {
        BrandEntity entity = BrandEntity.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
        return BrandDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public BrandDTO update(Long id, PostBrandDTO dto) {
        BrandEntity entity = getEntity(id);
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        return BrandDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Marca nao encontrada: " + id);
        }
        repository.deleteById(id);
    }

    private BrandEntity getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Marca nao encontrada: " + id));
    }
}
