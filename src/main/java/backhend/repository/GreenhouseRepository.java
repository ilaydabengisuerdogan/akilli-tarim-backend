package backhend.repository;

import backhend.entity.Greenhouse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GreenhouseRepository extends JpaRepository<Greenhouse, Long> {
    List<Greenhouse> findByUserId(Long userId);
}