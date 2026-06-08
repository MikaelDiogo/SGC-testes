package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.report.DashboardReportDTO;
import br.edu.fpo.Backend_SGC.enums.AssetStatus;
import br.edu.fpo.Backend_SGC.enums.AuditStatus;
import br.edu.fpo.Backend_SGC.enums.StatusCalled;
import br.edu.fpo.Backend_SGC.repositories.gestao.ISectorRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.IUserRepository;
import br.edu.fpo.Backend_SGC.repositories.historico.IAuditRepository;
import br.edu.fpo.Backend_SGC.repositories.historico.ICalledRepository;
import br.edu.fpo.Backend_SGC.repositories.produtos.IAtivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final IAtivoRepository assetRepository;
    private final ICalledRepository serviceOrderRepository;
    private final IAuditRepository auditRepository;
    private final IUserRepository userRepository;
    private final ISectorRepository sectorRepository;

    @Transactional(readOnly = true)
    public DashboardReportDTO getDashboard() {
        var assets = assetRepository.findAll();
        var assetsBySector = assets.stream()
                .filter(a -> a.getSector() != null)
                .collect(Collectors.groupingBy(
                        a -> a.getSector().getName(),
                        Collectors.counting()
                ));

        var ordersByStatus = serviceOrderRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        o -> o.getStatus().name(),
                        Collectors.counting()
                ));

        return DashboardReportDTO.builder()
                .totalAssets(assets.size())
                .activeAssets(assetRepository.countByStatus(AssetStatus.ATIVO))
                .maintenanceAssets(assetRepository.countByStatus(AssetStatus.MANUTENCAO))
                .decommissionedAssets(assetRepository.countByStatus(AssetStatus.BAIXADO))
                .openServiceOrders(serviceOrderRepository.findByStatus(StatusCalled.ABERTO).size()
                        + serviceOrderRepository.findByStatus(StatusCalled.EM_ATENDIMENTO).size()
                        + serviceOrderRepository.findByStatus(StatusCalled.AGUARDANDO_PECA).size())
                .pendingAudits(auditRepository.findByStatus(AuditStatus.PENDENTE).size()
                        + auditRepository.findByStatus(AuditStatus.EM_ANDAMENTO).size())
                .totalEmployees(userRepository.count())
                .totalSectors(sectorRepository.count())
                .assetsBySector(new HashMap<>(assetsBySector))
                .serviceOrdersByStatus(new HashMap<>(ordersByStatus))
                .build();
    }
}
