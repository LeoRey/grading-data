package excel.file.inser.proto.DTO;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@Getter
@Setter
@ToString
public class GradingExcelDTO {
    private String fileName;
    private String username;
    private String purpose;
    private Date readDate;
    private MultipartFile file;
}
