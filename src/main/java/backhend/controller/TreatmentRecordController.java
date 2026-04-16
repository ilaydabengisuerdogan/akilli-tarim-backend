package backhend.controller;

import backhend.entity.Greenhouse;
import backhend.entity.TreatmentRecord;
import backhend.exception.ResourceNotFoundException;
import backhend.repository.GreenhouseRepository;
import backhend.repository.TreatmentRecordRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/treatments")
public class TreatmentRecordController {

    private final TreatmentRecordRepository treatmentRecordRepository;
    private final GreenhouseRepository greenhouseRepository;

    public TreatmentRecordController(TreatmentRecordRepository treatmentRecordRepository, GreenhouseRepository greenhouseRepository) {
        this.treatmentRecordRepository = treatmentRecordRepository;
        this.greenhouseRepository = greenhouseRepository;
    }

    @GetMapping
    public List<TreatmentRecord> getAllTreatments() {
        return treatmentRecordRepository.findAll();
    }

    @GetMapping("/{greenhouseId}")
    public List<TreatmentRecord> getByGreenhouse(@PathVariable Long greenhouseId) {
        return treatmentRecordRepository.findByGreenhouseId(greenhouseId);
    }

    @PostMapping("/{greenhouseId}")
    public TreatmentRecord createTreatment(@PathVariable Long greenhouseId, @RequestBody TreatmentRecord treatmentRecord) {
        Greenhouse greenhouse = greenhouseRepository.findById(greenhouseId)
                .orElseThrow(() -> new ResourceNotFoundException("Sera bulunamadı"));

        treatmentRecord.setGreenhouse(greenhouse);
        treatmentRecord.setAppliedAt(LocalDateTime.now());

        return treatmentRecordRepository.save(treatmentRecord);
    }
}