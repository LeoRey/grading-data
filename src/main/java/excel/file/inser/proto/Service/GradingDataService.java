package excel.file.inser.proto.Service;

import excel.file.inser.proto.DTO.GradingExcelDTO;
import excel.file.inser.proto.Entity.GradingData;
import excel.file.inser.proto.Repository.GradingDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class GradingDataService {

    @Autowired
    GradingDataRepository gradingDataRepository;

    @Autowired
    RestTemplate restTemplate;

    @Value("${excel.reader.url}")
    private String excelReaderUrl;


    public ResponseEntity<?> saveToDBFromExcel(GradingExcelDTO input) throws IOException {
        ByteArrayResource resourceFile = new ByteArrayResource(input.getFile().getBytes()) {
            @Override
            public String getFilename() {
                return input.getFile().getOriginalFilename();
            }
            public String getContentType() {
                return input.getFile().getContentType();
            }
        };
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", resourceFile);
        body.add("username", input.getUsername());
        body.add("purpose", input.getPurpose());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
        ResponseEntity<List> response = restTemplate.exchange(
                excelReaderUrl,
                HttpMethod.POST,
                requestEntity,
                List.class
        );
        if (!response.getStatusCode().is2xxSuccessful()) {
            return ResponseEntity.status(response.getStatusCode())
                    .body(Map.of(
                            "message", "Excel Reader returned error",
                            "body", response.getBody()
                    ));
        }
        List<HashMap<String, Object>> excelData = response.getBody();
        List<GradingData> dataToSave = excelData.stream()
                .map(row -> {
                    GradingData gd = new GradingData();
                    gd.setId(UUID.randomUUID());
                    gd.setName((String) row.getOrDefault("NAME", ""));
                    gd.setGrade((String) row.getOrDefault("GRADE", ""));
                    gd.setClassroom((String) row.getOrDefault("CLASSROOM", ""));
                    gd.setSubject((String) row.getOrDefault("SUBJECT", ""));
                    gd.setCreatedBy(input.getUsername());
                    gd.setSemester((String) row.getOrDefault("SEMESTER", ""));
                    gd.setCreatedMedia("EXCEL_UPLOAD");
                    gd.setCreatedAt(new Date());
                    return gd;
                })
                .filter(gd -> !gd.getName().isBlank())
                .collect(Collectors.toList());
        gradingDataRepository.saveAll(dataToSave);
        return ResponseEntity.ok("Successfully Insert data");
    }
}
