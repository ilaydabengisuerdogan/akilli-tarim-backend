package backhend.repository;

import backhend.entity.IrrigationLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IrrigationLogRepository extends JpaRepository<IrrigationLog, Long> {
    List<IrrigationLog> findByGreenhouseId(Long greenhouseId);
}