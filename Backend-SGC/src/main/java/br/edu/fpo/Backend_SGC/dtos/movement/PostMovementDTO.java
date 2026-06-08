package br.edu.fpo.Backend_SGC.dtos.movement;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PostMovementDTO {
    @NotNull
    private Long assetId;
    @NotNull
    private Long toSectorId;
    private Long movedById;
    private String reason;
}
