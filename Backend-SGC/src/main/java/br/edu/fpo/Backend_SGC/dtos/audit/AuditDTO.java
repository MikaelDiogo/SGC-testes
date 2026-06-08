package br.edu.fpo.Backend_SGC.dtos.audit;

import br.edu.fpo.Backend_SGC.entities.historico.AuditEntity;
import br.edu.fpo.Backend_SGC.enums.AuditStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AuditDTO {
    private Long id;
    private String title;
    private LocalDateTime auditDate;
    private Long auditorId;
    private String auditorName;
    private Long sectorId;
    private String sectorName;
    private AuditStatus status;
    private String notes;
    private String findings;

    public static AuditDTO fromEntity(AuditEntity entity) {
        return AuditDTO.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .auditDate(entity.getAuditDate())
                .auditorId(entity.getAuditor() != null ? entity.getAuditor().getId() : null)
                .auditorName(entity.getAuditor() != null ? entity.getAuditor().getName() : null)
                .sectorId(entity.getSector() != null ? entity.getSector().getId() : null)
                .sectorName(entity.getSector() != null ? entity.getSector().getName() : null)
                .status(entity.getStatus())
                .notes(entity.getNotes())
                .findings(entity.getFindings())
                .build();
    }
}
