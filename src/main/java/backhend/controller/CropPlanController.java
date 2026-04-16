package backhend.controller;

import backhend.entity.CropPlan;
import backhend.entity.Greenhouse;
import backhend.exception.ResourceNotFoundException;
import backhend.repository.GreenhouseRepository;
import backhend.service.CropPlanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/crop-plans")
public class CropPlanController {

    private final CropPlanService cropPlanService;
    private final GreenhouseRepository greenhouseRepository;

    public CropPlanController(CropPlanService cropPlanService, GreenhouseRepository greenhouseRepository) {
        this.cropPlanService = cropPlanService;
        this.greenhouseRepository = greenhouseRepository;
    }

    @GetMapping
    public List<CropPlan> getAllCropPlans() {
        return cropPlanService.getAllCropPlans();
    }

    @GetMapping("/{greenhouseId}")
    public List<CropPlan> getByGreenhouse(@PathVariable Long greenhouseId) {
        return cropPlanService.getByGreenhouseId(greenhouseId);
    }

    @PostMapping("/{greenhouseId}")
    public CropPlan createCropPlan(@PathVariable Long greenhouseId, @RequestBody CropPlan cropPlan) {
        Greenhouse greenhouse = greenhouseRepository.findById(greenhouseId)
                .orElseThrow(() -> new ResourceNotFoundException("Sera bulunamadı"));

        cropPlan.setGreenhouse(greenhouse);
        return cropPlanService.createCropPlan(cropPlan);
    }
}