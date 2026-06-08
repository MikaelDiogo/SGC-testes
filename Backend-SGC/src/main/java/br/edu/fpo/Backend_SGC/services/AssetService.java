package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.asset.AssetDTO;
import br.edu.fpo.Backend_SGC.dtos.asset.PostAssetDTO;
import br.edu.fpo.Backend_SGC.entities.produtos.AtivoEntity;
import br.edu.fpo.Backend_SGC.exceptions.BusinessException;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.IBuildingRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.ISectorRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.IUserRepository;
import br.edu.fpo.Backend_SGC.repositories.produtos.IAtivoRepository;
import br.edu.fpo.Backend_SGC.repositories.produtos.IProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {

    private final IAtivoRepository repository;
    private final IProductRepository productRepository;
    private final ISectorRepository sectorRepository;
    private final IBuildingRepository buildingRepository;
    private final IUserRepository userRepository;

    @Transactional(readOnly = true)
    public List<AssetDTO> findAll() {
        return repository.findAll().stream().map(AssetDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public AssetDTO findById(Long id) {
        return AssetDTO.fromEntity(getEntity(id));
    }

    @Transactional
    public AssetDTO create(PostAssetDTO dto) {
        if (repository.findByPatrimonyTag(dto.getPatrimonyTag()).isPresent()) {
            throw new BusinessException("Etiqueta patrimonial ja cadastrada");
        }
        AtivoEntity entity = AtivoEntity.builder()
                .patrimonyTag(dto.getPatrimonyTag())
                .status(dto.getStatus())
                .acquisitionDate(dto.getAcquisitionDate())
                .acquisitionValue(dto.getAcquisitionValue())
                .notes(dto.getNotes())
                .build();
        applyRelations(entity, dto);
        return AssetDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public AssetDTO update(Long id, PostAssetDTO dto) {
        AtivoEntity entity = getEntity(id);
        repository.findByPatrimonyTag(dto.getPatrimonyTag()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new BusinessException("Etiqueta patrimonial ja cadastrada");
            }
        });
        entity.setPatrimonyTag(dto.getPatrimonyTag());
        entity.setStatus(dto.getStatus());
        entity.setAcquisitionDate(dto.getAcquisitionDate());
        entity.setAcquisitionValue(dto.getAcquisitionValue());
        entity.setNotes(dto.getNotes());
        applyRelations(entity, dto);
        return AssetDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Ativo nao encontrado: " + id);
        }
        repository.deleteById(id);
    }

    private AtivoEntity getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ativo nao encontrado: " + id));
    }

    private void applyRelations(AtivoEntity entity, PostAssetDTO dto) {
        if (dto.getProductId() != null) {
            entity.setProduct(productRepository.findById(dto.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Produto nao encontrado: " + dto.getProductId())));
        } else {
            entity.setProduct(null);
        }
        if (dto.getSectorId() != null) {
            entity.setSector(sectorRepository.findById(dto.getSectorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Setor nao encontrado: " + dto.getSectorId())));
        } else {
            entity.setSector(null);
        }
        if (dto.getBuildingId() != null) {
            entity.setBuilding(buildingRepository.findById(dto.getBuildingId())
                    .orElseThrow(() -> new ResourceNotFoundException("Estrutura nao encontrada: " + dto.getBuildingId())));
        } else {
            entity.setBuilding(null);
        }
        if (dto.getResponsibleId() != null) {
            entity.setResponsible(userRepository.findById(dto.getResponsibleId())
                    .orElseThrow(() -> new ResourceNotFoundException("Responsavel nao encontrado: " + dto.getResponsibleId())));
        } else {
            entity.setResponsible(null);
        }
    }
}
