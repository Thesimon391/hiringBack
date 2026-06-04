package com.hrmanagement.controller;

import com.hrmanagement.dto.response.ApplicationResponse;
import com.hrmanagement.usecase.ApplicationUseCase;
import com.hrmanagement.usecase.ContractUseCase;
import com.hrmanagement.usecase.EmployeeUseCase;
import com.hrmanagement.usecase.UserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final EmployeeUseCase employeeUseCase;
    private final ContractUseCase contractUseCase;
    private final UserUseCase userUseCase;
    private final ApplicationUseCase applicationUseCase;

    /** GET /api/analytics/employees.csv */
    @GetMapping("/employees.csv")
    public ResponseEntity<byte[]> downloadEmployeesCsv() throws Exception {
        return csvResponse(employeeUseCase.exportCsv(), "employees.csv");
    }

    /** GET /api/analytics/contracts.csv */
    @GetMapping("/contracts.csv")
    public ResponseEntity<byte[]> downloadContractsCsv() throws Exception {
        return csvResponse(contractUseCase.exportCsv(), "contracts.csv");
    }

    /** GET /api/analytics/users.csv */
    @GetMapping("/users.csv")
    public ResponseEntity<byte[]> downloadUsersCsv() throws Exception {
        // Build a lightweight CSV from the user list (no tokens exposed)
        StringBuilder sb = new StringBuilder("id,full_name,document_type,document_number,age,role\n");
        userUseCase.findAll().forEach(u ->
                sb.append(u.getId()).append(',')
                        .append(u.getFullName()).append(',')
                        .append(u.getDocumentType()).append(',')
                        .append(u.getDocumentNumber()).append(',')
                        .append(u.getAge()).append(',')
                        .append(u.getRole()).append('\n'));
        return csvResponse(sb.toString().getBytes(), "users.csv");
    }


    @PostMapping(value = "/import/applications", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<List<ApplicationResponse>> importApplicationsCsv(
            @RequestParam("file") MultipartFile file) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(applicationUseCase.importFromCsv(file.getInputStream()));
    }

    // ── helper ──────────────────────────────────────────────────────────────

    private ResponseEntity<byte[]> csvResponse(byte[] data, String filename) {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                .contentLength(data.length)
                .body(data);
    }
}
