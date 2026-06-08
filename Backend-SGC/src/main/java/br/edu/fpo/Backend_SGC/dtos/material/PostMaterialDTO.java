package br.edu.fpo.Backend_SGC.dtos.material;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PostMaterialDTO {
    @NotBlank
    private String name;
    private String description;
    private String unit;
}
