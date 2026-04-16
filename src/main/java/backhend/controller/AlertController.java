package backhend.controller;

import backhend.entity.Alert;
import backhend.entity.Greenhouse;
import backhend.exception.ResourceNotFoundException;
import backhend.repository.AlertRepository;
import backhend.repository.GreenhouseRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    private final AlertRepository alertRepository;
    private final GreenhouseRepository greenhouseRepository;

    public AlertController(AlertRepository alertRepository, GreenhouseRepository greenhouseRepository) {
        this.alertRepository = alertRepository;
        this.greenhouseRepository = greenhouseRepository;
    }

    @GetMapping
    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }

    @GetMapping("/{greenhouseId}")
    public List<Alert> getAlertsByGreenhouse(@PathVariable Long greenhouseId) {
        return alertRepository.findByGreenhouseId(greenhouseId);
    }

    @PostMapping("/{greenhouseId}")
    public Alert createAlert(@PathVariable Long greenhouseId, @RequestBody Alert alert) {
        Greenhouse greenhouse = greenhouseRepository.findById(greenhouseId)
                .orElseThrow(() -> new ResourceNotFoundException("Sera bulunamadı"));

        alert.setGreenhouse(greenhouse);
        alert.setCreatedAt(LocalDateTime.now());

        return alertRepository.save(alert);
    }
}