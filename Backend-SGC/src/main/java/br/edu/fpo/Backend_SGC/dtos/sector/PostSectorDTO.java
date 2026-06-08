package br.edu.fpo.Backend_SGC.dtos.sector;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PostSectorDTO {
    @NotBlank
    private String name;
    private String description;
    private Long buildingId;
    private Long enterpriseId;
}
