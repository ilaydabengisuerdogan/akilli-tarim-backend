package backhend.controller;

import backhend.entity.Greenhouse;
import backhend.entity.SensorData;
import backhend.repository.GreenhouseRepository;
import backhend.repository.SensorDataRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sensor-data")
public class SensorDataController {

    private final SensorDataRepository sensorDataRepository;
    private final GreenhouseRepository greenhouseRepository;

    public SensorDataController(SensorDataRepository sensorDataRepository, GreenhouseRepository greenhouseRepository) {
        this.sensorDataRepository = sensorDataRepository;
        this.greenhouseRepository = greenhouseRepository;
    }

    @GetMapping("/{greenhouseId}")
    public List<SensorData> getSensorData(@PathVariable Long greenhouseId) {
        return sensorDataRepository.findByGreenhouseIdOrderByRecordedAtDesc(greenhouseId);
    }

    @PostMapping("/{greenhouseId}")
    public SensorData addSensorData(@PathVariable Long greenhouseId, @RequestBody SensorData sensorData) {
        Greenhouse greenhouse = greenhouseRepository.findById(greenhouseId).orElseThrow();
        sensorData.setGreenhouse(greenhouse);
        sensorData.setRecordedAt(LocalDateTime.now());
        return sensorDataRepository.save(sensorData);
    }
}
