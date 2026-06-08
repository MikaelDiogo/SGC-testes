package br.edu.fpo.Backend_SGC.dtos.brand;

import br.edu.fpo.Backend_SGC.entities.gestao.BrandEntity;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BrandDTO {
    private Long id;
    private String name;
    private String description;

    public static BrandDTO fromEntity(BrandEntity entity) {
        return BrandDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }
}
