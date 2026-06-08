package br.edu.fpo.Backend_SGC.dtos.product;

import br.edu.fpo.Backend_SGC.entities.produtos.ProductEntity;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductDTO {
    private Long id;
    private String name;
    private String model;
    private String description;
    private Long brandId;
    private String brandName;
    private Long materialId;
    private String materialName;

    public static ProductDTO fromEntity(ProductEntity entity) {
        return ProductDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .model(entity.getModel())
                .description(entity.getDescription())
                .brandId(entity.getBrand() != null ? entity.getBrand().getId() : null)
                .brandName(entity.getBrand() != null ? entity.getBrand().getName() : null)
                .materialId(entity.getMaterial() != null ? entity.getMaterial().getId() : null)
                .materialName(entity.getMaterial() != null ? entity.getMaterial().getName() : null)
                .build();
    }
}
