package br.edu.fpo.Backend_SGC.controller;

import br.edu.fpo.Backend_SGC.dtos.report.DashboardReportDTO;
import br.edu.fpo.Backend_SGC.services.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardReportDTO> dashboard() {
        return ResponseEntity.ok(reportService.getDashboard());
    }
}
