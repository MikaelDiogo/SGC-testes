package br.edu.fpo.Backend_SGC.dtos.brand;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PostBrandDTO {
    @NotBlank
    private String name;
    private String description;
}
