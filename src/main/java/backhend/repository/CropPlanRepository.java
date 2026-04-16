package backhend.repository;

import backhend.entity.CropPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CropPlanRepository extends JpaRepository<CropPlan, Long> {
    List<CropPlan> findByGreenhouseId(Long greenhouseId);
}