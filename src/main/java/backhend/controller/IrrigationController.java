package backhend.controller;

import backhend.entity.IrrigationLog;
import backhend.service.IrrigationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/irrigation")
public class IrrigationController {

    private final IrrigationService irrigationService;

    public IrrigationController(IrrigationService irrigationService) {
        this.irrigationService = irrigationService;
    }

    @PostMapping("/start/{greenhouseId}")
    public IrrigationLog startIrrigation(@PathVariable Long greenhouseId) {
        return irrigationService.startIrrigation(greenhouseId);
    }

    @GetMapping("/logs")
    public List<IrrigationLog> getAllLogs() {
        return irrigationService.getAllLogs();
    }

    @GetMapping("/logs/{greenhouseId}")
    public List<IrrigationLog> getLogsByGreenhouse(@PathVariable Long greenhouseId) {
        return irrigationService.getLogsByGreenhouseId(greenhouseId);
    }
}