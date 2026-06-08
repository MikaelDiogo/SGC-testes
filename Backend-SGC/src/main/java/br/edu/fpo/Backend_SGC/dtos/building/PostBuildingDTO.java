package br.edu.fpo.Backend_SGC.dtos.building;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PostBuildingDTO {
    @NotBlank
    private String name;
    private String type;
    private String description;
    private Long parentId;
    private Long enterpriseId;
}
