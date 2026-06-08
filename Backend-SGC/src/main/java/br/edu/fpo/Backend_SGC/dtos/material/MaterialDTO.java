package br.edu.fpo.Backend_SGC.dtos.material;

import br.edu.fpo.Backend_SGC.entities.gestao.MaterialEntity;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MaterialDTO {
    private Long id;
    private String name;
    private String description;
    private String unit;

    public static MaterialDTO fromEntity(MaterialEntity entity) {
        return MaterialDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .unit(entity.getUnit())
                .build();
    }
}
