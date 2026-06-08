package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.product.PostProductDTO;
import br.edu.fpo.Backend_SGC.dtos.product.ProductDTO;
import br.edu.fpo.Backend_SGC.entities.produtos.ProductEntity;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.IBrandRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.IMaterialRepository;
import br.edu.fpo.Backend_SGC.repositories.produtos.IProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final IProductRepository repository;
    private final IBrandRepository brandRepository;
    private final IMaterialRepository materialRepository;

    @Transactional(readOnly = true)
    public List<ProductDTO> findAll() {
        return repository.findAll().stream().map(ProductDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public ProductDTO findById(Long id) {
        return ProductDTO.fromEntity(getEntity(id));
    }

    @Transactional
    public ProductDTO create(PostProductDTO dto) {
        ProductEntity entity = ProductEntity.builder()
                .name(dto.getName())
                .model(dto.getModel())
                .description(dto.getDescription())
                .build();
        applyRelations(entity, dto);
        return ProductDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public ProductDTO update(Long id, PostProductDTO dto) {
        ProductEntity entity = getEntity(id);
        entity.setName(dto.getName());
        entity.setModel(dto.getModel());
        entity.setDescription(dto.getDescription());
        applyRelations(entity, dto);
        return ProductDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Produto nao encontrado: " + id);
        }
        repository.deleteById(id);
    }

    private ProductEntity getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto nao encontrado: " + id));
    }

    private void applyRelations(ProductEntity entity, PostProductDTO dto) {
        if (dto.getBrandId() != null) {
            entity.setBrand(brandRepository.findById(dto.getBrandId())
                    .orElseThrow(() -> new ResourceNotFoundException("Marca nao encontrada: " + dto.getBrandId())));
        } else {
            entity.setBrand(null);
        }
        if (dto.getMaterialId() != null) {
            entity.setMaterial(materialRepository.findById(dto.getMaterialId())
                    .orElseThrow(() -> new ResourceNotFoundException("Material nao encontrado: " + dto.getMaterialId())));
        } else {
            entity.setMaterial(null);
        }
    }
}
