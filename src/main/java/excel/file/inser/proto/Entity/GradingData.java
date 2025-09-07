package excel.file.inser.proto.Entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.Date;
import java.util.UUID;

@Getter
@Setter
@ToString
@Entity(
        name = "grading_data"
)
public class GradingData {
    @Id
    @Column(name = "id")
    private UUID id;
    @Column(name = "name")
    private String name;
    @Column(name = "grade")
    private String grade;
    @Column(name = "classroom")
    private String classroom;
    @Column(name = "subject")
    private String subject;
    @Column(name = "created_by")
    private String createdBy;
    @Column(name = "semester")
    private String semester;
    @Column(name = "created_media")
    private String createdMedia;
    @Column(name = "created_at")
    private Date createdAt;
}
