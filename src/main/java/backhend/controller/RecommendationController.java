package backhend.controller;

import backhend.entity.Alert;
import backhend.entity.Greenhouse;
import backhend.entity.IrrigationLog;
import backhend.entity.SensorData;
import backhend.repository.AlertRepository;
import backhend.repository.GreenhouseRepository;
import backhend.repository.IrrigationLogRepository;
import backhend.repository.SensorDataRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {

    private final SensorDataRepository sensorDataRepository;
    private final IrrigationLogRepository irrigationLogRepository;
    private final GreenhouseRepository greenhouseRepository;
    private final AlertRepository alertRepository;

    public RecommendationController(SensorDataRepository sensorDataRepository,
                                    IrrigationLogRepository irrigationLogRepository,
                                    GreenhouseRepository greenhouseRepository,
                                    AlertRepository alertRepository) {
        this.sensorDataRepository = sensorDataRepository;
        this.irrigationLogRepository = irrigationLogRepository;
        this.greenhouseRepository = greenhouseRepository;
        this.alertRepository = alertRepository;
    }

    @GetMapping("/irrigation/{greenhouseId}")
    public String getIrrigationRecommendation(@PathVariable Long greenhouseId) {

        List<SensorData> dataList =
                sensorDataRepository.findByGreenhouseIdOrderByRecordedAtDesc(greenhouseId);

        if (dataList.isEmpty()) {
            return "Sensör verisi yok";
        }

        SensorData latest = dataList.get(0);

        // Basit bir eşik kontrolü
        if (latest.getSoilMoisture() != null && latest.getSoilMoisture() < 30) {

            Greenhouse greenhouse = greenhouseRepository.findById(greenhouseId).orElseThrow();

            // Otomatik kayıtlar
            IrrigationLog log = new IrrigationLog();
            log.setGreenhouse(greenhouse);
            log.setStartedAt(LocalDateTime.now());
            log.setStatus("AUTOMATIC");
            log.setTriggeredBy("SYSTEM");
            log.setNote("Toprak nemi düşük (" + latest.getSoilMoisture() + ") - otomatik sulama önerildi");
            irrigationLogRepository.save(log);

            Alert alert = new Alert();
            alert.setGreenhouse(greenhouse);
            alert.setAlertType("SOIL_MOISTURE");
            alert.setLevel("HIGH");
            alert.setMessage("Toprak nemi kritik seviyede: " + latest.getSoilMoisture() + ". Sulama önerildi.");
            alert.setCreatedAt(LocalDateTime.now());
            alertRepository.save(alert);

            return "Sulama önerilir 💧 (Otomatik log ve alarm oluşturuldu)";
        } else {
            return "Sulamaya gerek yok 🌱 (Nem seviyesi yeterli)";
        }
    }
}