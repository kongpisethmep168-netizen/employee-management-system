import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@PostMapping("/reports")
public ResponseEntity<byte[]> generateReport(
        @Valid @RequestBody com.example.ems.dto.ReportFilterRequest filterRequest) {

    byte[] reportData = reportService.generateReport(filterRequest);
    return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=report.xlsx")
            .body(reportData);
}