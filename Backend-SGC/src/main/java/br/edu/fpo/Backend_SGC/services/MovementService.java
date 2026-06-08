package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.movement.MovementDTO;
import br.edu.fpo.Backend_SGC.dtos.movement.PostMovementDTO;
import br.edu.fpo.Backend_SGC.entities.gestao.SectorEntity;
import br.edu.fpo.Backend_SGC.entities.historico.MovementEntity;
import br.edu.fpo.Backend_SGC.entities.produtos.AtivoEntity;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.ISectorRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.IUserRepository;
import br.edu.fpo.Backend_SGC.repositories.historico.IMovementRepository;
import br.edu.fpo.Backend_SGC.repositories.produtos.IAtivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovementService {

    private final IMovementRepository repository;
    private final IAtivoRepository assetRepository;
    private final ISectorRepository sectorRepository;
    private final IUserRepository userRepository;

    @Transactional(readOnly = true)
    public List<MovementDTO> findAll() {
        return repository.findAll().stream().map(MovementDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public List<MovementDTO> findByAsset(Long assetId) {
        return repository.findByAssetIdOrderByMovementDateDesc(assetId)
                .stream().map(MovementDTO::fromEntity).toList();
    }

    @Transactional
    public MovementDTO create(PostMovementDTO dto) {
        AtivoEntity asset = assetRepository.findById(dto.getAssetId())
                .orElseThrow(() -> new ResourceNotFoundException("Ativo nao encontrado: " + dto.getAssetId()));
        SectorEntity toSector = sectorRepository.findById(dto.getToSectorId())
                .orElseThrow(() -> new ResourceNotFoundException("Setor destino nao encontrado: " + dto.getToSectorId()));

        SectorEntity fromSector = asset.getSector();

        MovementEntity movement = MovementEntity.builder()
                .asset(asset)
                .fromSector(fromSector)
                .toSector(toSector)
                .movementDate(LocalDateTime.now())
                .reason(dto.getReason())
                .build();

        if (dto.getMovedById() != null) {
            movement.setMovedBy(userRepository.findById(dto.getMovedById())
                    .orElseThrow(() -> new ResourceNotFoundException("Usuario nao encontrado: " + dto.getMovedById())));
        }

        asset.setSector(toSector);
        assetRepository.save(asset);

        return MovementDTO.fromEntity(repository.save(movement));
    }
}
