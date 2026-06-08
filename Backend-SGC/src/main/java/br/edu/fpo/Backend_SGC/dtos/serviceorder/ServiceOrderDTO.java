package br.edu.fpo.Backend_SGC.dtos.serviceorder;

import br.edu.fpo.Backend_SGC.entities.historico.CalledEntity;
import br.edu.fpo.Backend_SGC.enums.StatusCalled;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ServiceOrderDTO {
    private Long id;
    private String title;
    private String description;
    private StatusCalled status;
    private Long assetId;
    private String assetTag;
    private Long reporterId;
    private String reporterName;
    private Long assigneeId;
    private String assigneeName;
    private LocalDateTime createdAt;
    private LocalDateTime closedAt;
    private String maintenanceNotes;

    public static ServiceOrderDTO fromEntity(CalledEntity entity) {
        return ServiceOrderDTO.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .status(entity.getStatus())
                .assetId(entity.getAsset() != null ? entity.getAsset().getId() : null)
                .assetTag(entity.getAsset() != null ? entity.getAsset().getPatrimonyTag() : null)
                .reporterId(entity.getReporter() != null ? entity.getReporter().getId() : null)
                .reporterName(entity.getReporter() != null ? entity.getReporter().getName() : null)
                .assigneeId(entity.getAssignee() != null ? entity.getAssignee().getId() : null)
                .assigneeName(entity.getAssignee() != null ? entity.getAssignee().getName() : null)
                .createdAt(entity.getCreatedAt())
                .closedAt(entity.getClosedAt())
                .maintenanceNotes(entity.getMaintenanceNotes())
                .build();
    }
}
