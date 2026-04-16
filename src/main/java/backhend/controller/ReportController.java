package backhend.controller;

import backhend.repository.AlertRepository;
import backhend.repository.CropPlanRepository;
import backhend.repository.GreenhouseRepository;
import backhend.repository.IrrigationLogRepository;
import backhend.repository.SensorDataRepository;
import backhend.repository.TreatmentRecordRepository;
import backhend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final UserRepository userRepository;
    private final GreenhouseRepository greenhouseRepository;
    private final SensorDataRepository sensorDataRepository;
    private final CropPlanRepository cropPlanRepository;
    private final IrrigationLogRepository irrigationLogRepository;
    private final AlertRepository alertRepository;
    private final TreatmentRecordRepository treatmentRecordRepository;

    public ReportController(UserRepository userRepository,
                            GreenhouseRepository greenhouseRepository,
                            SensorDataRepository sensorDataRepository,
                            CropPlanRepository cropPlanRepository,
                            IrrigationLogRepository irrigationLogRepository,
                            AlertRepository alertRepository,
                            TreatmentRecordRepository treatmentRecordRepository) {
        this.userRepository = userRepository;
        this.greenhouseRepository = greenhouseRepository;
        this.sensorDataRepository = sensorDataRepository;
        this.cropPlanRepository = cropPlanRepository;
        this.irrigationLogRepository = irrigationLogRepository;
        this.alertRepository = alertRepository;
        this.treatmentRecordRepository = treatmentRecordRepository;
    }

    @GetMapping
    public Map<String, Object> getSystemReport() {
        Map<String, Object> report = new HashMap<>();
        report.put("totalUsers", userRepository.count());
        report.put("totalGreenhouses", greenhouseRepository.count());
        report.put("totalSensorRecords", sensorDataRepository.count());
        report.put("totalCropPlans", cropPlanRepository.count());
        report.put("totalIrrigationLogs", irrigationLogRepository.count());
        report.put("totalAlerts", alertRepository.count());
        report.put("totalTreatmentRecords", treatmentRecordRepository.count());
        return report;
    }
}