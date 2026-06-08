package br.edu.fpo.Backend_SGC.dtos.product;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PostProductDTO {
    @NotBlank
    private String name;
    private String model;
    private String description;
    private Long brandId;
    private Long materialId;
}
