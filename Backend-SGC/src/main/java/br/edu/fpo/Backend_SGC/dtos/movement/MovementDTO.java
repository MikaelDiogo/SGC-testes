package br.edu.fpo.Backend_SGC.dtos.movement;

import br.edu.fpo.Backend_SGC.entities.historico.MovementEntity;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class MovementDTO {
    private Long id;
    private Long assetId;
    private String assetTag;
    private Long fromSectorId;
    private String fromSectorName;
    private Long toSectorId;
    private String toSectorName;
    private Long movedById;
    private String movedByName;
    private LocalDateTime movementDate;
    private String reason;

    public static MovementDTO fromEntity(MovementEntity entity) {
        return MovementDTO.builder()
                .id(entity.getId())
                .assetId(entity.getAsset() != null ? entity.getAsset().getId() : null)
                .assetTag(entity.getAsset() != null ? entity.getAsset().getPatrimonyTag() : null)
                .fromSectorId(entity.getFromSector() != null ? entity.getFromSector().getId() : null)
                .fromSectorName(entity.getFromSector() != null ? entity.getFromSector().getName() : null)
                .toSectorId(entity.getToSector() != null ? entity.getToSector().getId() : null)
                .toSectorName(entity.getToSector() != null ? entity.getToSector().getName() : null)
                .movedById(entity.getMovedBy() != null ? entity.getMovedBy().getId() : null)
                .movedByName(entity.getMovedBy() != null ? entity.getMovedBy().getName() : null)
                .movementDate(entity.getMovementDate())
                .reason(entity.getReason())
                .build();
    }
}
