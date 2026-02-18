package com.encription.service.Impl;

import com.encription.CipherKeepApplication;
import com.encription.dto.SecretResponseDTO;
import com.encription.service.ReportService;
import com.encription.service.SecretService;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private SecretService secretService;

    @Value("${app.report.export-dir:reports}")
    private String exportDir;

    public String exportString(String reportFormat) {

        CipherKeepApplication.logger.info(
                "Starting report generation in {} format", reportFormat);

        try {

            // Build OS-independent path
            Path reportPath = Paths.get(exportDir);

            // Create directory if not exists
            if (!Files.exists(reportPath)) {
                Files.createDirectories(reportPath);
            }

            String fileName = "secrets." + reportFormat.toLowerCase();
            Path outputFile = reportPath.resolve(fileName);

            // Fetch data
            List<SecretResponseDTO> allSecrets = secretService.getAllSecret();

            CipherKeepApplication.logger.debug(
                    "Retrieved {} secret(s) to include in report",
                    allSecrets.size());

            // Load JRXML
            File file = ResourceUtils.getFile("classpath:secrets_details.jrxml");

            JasperReport jasperReport = JasperCompileManager.compileReport(
                    file.getAbsolutePath());

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(allSecrets);

            Map<String, Object> parameters = new HashMap<>();
            parameters.put("createdBy", "System");

            JasperPrint jasperPrint = JasperFillManager.fillReport(
                    jasperReport,
                    parameters,
                    dataSource);

            // Export
            if ("html".equalsIgnoreCase(reportFormat)) {

                JasperExportManager.exportReportToHtmlFile(
                        jasperPrint,
                        outputFile.toString());

            } else if ("pdf".equalsIgnoreCase(reportFormat)) {

                JasperExportManager.exportReportToPdfFile(
                        jasperPrint,
                        outputFile.toString());

            } else {
                throw new IllegalArgumentException(
                        "Unsupported format: " + reportFormat);
            }

            CipherKeepApplication.logger.info(
                    "Report generated at: {}",
                    outputFile.toAbsolutePath());

            return "Report generated at: " + outputFile.toAbsolutePath();

        } catch (Exception e) {

            CipherKeepApplication.logger.error(
                    "Report generation failed", e);

            throw new RuntimeException("Report generation failed", e);
        }
    }
}
