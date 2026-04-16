package backhend.controller;

import backhend.entity.Sensor;
import backhend.service.SensorService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensors")
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    @GetMapping("/greenhouse/{greenhouseId}")
    public List<Sensor> getSensorsByGreenhouse(@PathVariable Long greenhouseId) {
        return sensorService.getAllByGreenhouseId(greenhouseId);
    }

    @PostMapping("/{greenhouseId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('GREENHOUSE_MANAGER')")
    public Sensor addSensor(@PathVariable Long greenhouseId, @RequestBody Sensor sensor) {
        return sensorService.addSensor(greenhouseId, sensor);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('GREENHOUSE_MANAGER')")
    public Sensor updateSensor(@PathVariable Long id, @RequestBody Sensor sensor) {
        return sensorService.updateSensor(id, sensor);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteSensor(@PathVariable Long id) {
        sensorService.deleteSensor(id);
    }
}