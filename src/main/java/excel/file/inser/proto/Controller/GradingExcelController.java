package excel.file.inser.proto.Controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import excel.file.inser.proto.DTO.GradingExcelDTO;
import excel.file.inser.proto.Service.GradingDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/grading")
@JsonIgnoreProperties
public class GradingExcelController {
    @Autowired
    GradingDataService gradingDataService;

    @PostMapping("/insert-via-excel")
    public ResponseEntity<?> insertViaExcel(@ModelAttribute GradingExcelDTO input) throws IOException {
        return gradingDataService.saveToDBFromExcel(input);
    }
}
