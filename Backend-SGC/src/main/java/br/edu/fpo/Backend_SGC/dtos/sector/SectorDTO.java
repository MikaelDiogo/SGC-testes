package br.edu.fpo.Backend_SGC.dtos.sector;

import br.edu.fpo.Backend_SGC.entities.gestao.SectorEntity;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SectorDTO {
    private Long id;
    private String name;
    private String description;
    private Long buildingId;
    private String buildingName;
    private Long enterpriseId;
    private String enterpriseName;

    public static SectorDTO fromEntity(SectorEntity entity) {
        return SectorDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .buildingId(entity.getBuilding() != null ? entity.getBuilding().getId() : null)
                .buildingName(entity.getBuilding() != null ? entity.getBuilding().getName() : null)
                .enterpriseId(entity.getEnterprise() != null ? entity.getEnterprise().getId() : null)
                .enterpriseName(entity.getEnterprise() != null ? entity.getEnterprise().getName() : null)
                .build();
    }
}
