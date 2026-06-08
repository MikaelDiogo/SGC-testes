package br.edu.fpo.Backend_SGC.dtos.report;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class DashboardReportDTO {
    private long totalAssets;
    private long activeAssets;
    private long maintenanceAssets;
    private long decommissionedAssets;
    private long openServiceOrders;
    private long pendingAudits;
    private long totalEmployees;
    private long totalSectors;
    private Map<String, Long> assetsBySector;
    private Map<String, Long> serviceOrdersByStatus;
}
