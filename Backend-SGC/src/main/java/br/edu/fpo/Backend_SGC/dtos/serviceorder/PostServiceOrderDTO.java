package br.edu.fpo.Backend_SGC.dtos.serviceorder;

import br.edu.fpo.Backend_SGC.enums.StatusCalled;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PostServiceOrderDTO {
    @NotBlank
    private String title;
    private String description;
    private StatusCalled status = StatusCalled.ABERTO;
    private Long assetId;
    private Long reporterId;
    private Long assigneeId;
    private String maintenanceNotes;
}
