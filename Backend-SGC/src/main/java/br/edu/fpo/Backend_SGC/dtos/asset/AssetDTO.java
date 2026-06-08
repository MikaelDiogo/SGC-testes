package br.edu.fpo.Backend_SGC.dtos.asset;

import br.edu.fpo.Backend_SGC.entities.produtos.AtivoEntity;
import br.edu.fpo.Backend_SGC.enums.AssetStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class AssetDTO {
    private Long id;
    private String patrimonyTag;
    private Long productId;
    private String productName;
    private Long sectorId;
    private String sectorName;
    private Long buildingId;
    private String buildingName;
    private AssetStatus status;
    private LocalDate acquisitionDate;
    private BigDecimal acquisitionValue;
    private Long responsibleId;
    private String responsibleName;
    private String notes;

    public static AssetDTO fromEntity(AtivoEntity entity) {
        return AssetDTO.builder()
                .id(entity.getId())
                .patrimonyTag(entity.getPatrimonyTag())
                .productId(entity.getProduct() != null ? entity.getProduct().getId() : null)
                .productName(entity.getProduct() != null ? entity.getProduct().getName() : null)
                .sectorId(entity.getSector() != null ? entity.getSector().getId() : null)
                .sectorName(entity.getSector() != null ? entity.getSector().getName() : null)
                .buildingId(entity.getBuilding() != null ? entity.getBuilding().getId() : null)
                .buildingName(entity.getBuilding() != null ? entity.getBuilding().getName() : null)
                .status(entity.getStatus())
                .acquisitionDate(entity.getAcquisitionDate())
                .acquisitionValue(entity.getAcquisitionValue())
                .responsibleId(entity.getResponsible() != null ? entity.getResponsible().getId() : null)
                .responsibleName(entity.getResponsible() != null ? entity.getResponsible().getName() : null)
                .notes(entity.getNotes())
                .build();
    }
}
