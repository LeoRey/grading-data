package excel.file.inser.proto.Repository;

import excel.file.inser.proto.Entity.GradingData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GradingDataRepository extends JpaRepository<GradingData, String> {
}
