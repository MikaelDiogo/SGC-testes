package br.edu.fpo.Backend_SGC.dtos.audit;

import br.edu.fpo.Backend_SGC.enums.AuditStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostAuditDTO {
    @NotBlank
    private String title;
    @NotNull
    private LocalDateTime auditDate;
    private Long auditorId;
    private Long sectorId;
    private AuditStatus status = AuditStatus.PENDENTE;
    private String notes;
    private String findings;
}
