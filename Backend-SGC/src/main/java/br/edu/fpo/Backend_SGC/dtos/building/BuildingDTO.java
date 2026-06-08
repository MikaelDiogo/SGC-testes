package br.edu.fpo.Backend_SGC.dtos.building;

import br.edu.fpo.Backend_SGC.entities.gestao.BuildingEntity;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BuildingDTO {
    private Long id;
    private String name;
    private String type;
    private String description;
    private Long parentId;
    private String parentName;
    private Long enterpriseId;
    private String enterpriseName;

    public static BuildingDTO fromEntity(BuildingEntity entity) {
        return BuildingDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .type(entity.getType())
                .description(entity.getDescription())
                .parentId(entity.getParent() != null ? entity.getParent().getId() : null)
                .parentName(entity.getParent() != null ? entity.getParent().getName() : null)
                .enterpriseId(entity.getEnterprise() != null ? entity.getEnterprise().getId() : null)
                .enterpriseName(entity.getEnterprise() != null ? entity.getEnterprise().getName() : null)
                .build();
    }
}
