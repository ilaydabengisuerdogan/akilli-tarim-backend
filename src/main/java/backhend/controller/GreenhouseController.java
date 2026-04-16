package backhend.controller;

import backhend.entity.Greenhouse;
import backhend.service.GreenhouseService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/greenhouses")
public class GreenhouseController {

    private final GreenhouseService greenhouseService;

    public GreenhouseController(GreenhouseService greenhouseService) {
        this.greenhouseService = greenhouseService;
    }

    @GetMapping
    public List<Greenhouse> getAllGreenhouses() {
        return greenhouseService.getAll();
    }

    @GetMapping("/{id}")
    public Greenhouse getGreenhouseById(@PathVariable Long id) {
        return greenhouseService.getById(id);
    }

    @PostMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('GREENHOUSE_MANAGER')")
    public Greenhouse createGreenhouse(@PathVariable Long userId, @RequestBody Greenhouse greenhouse) {
        return greenhouseService.create(greenhouse, userId);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('GREENHOUSE_MANAGER')")
    public Greenhouse updateGreenhouse(@PathVariable Long id, @RequestBody Greenhouse greenhouse) {
        return greenhouseService.update(id, greenhouse);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteGreenhouse(@PathVariable Long id) {
        greenhouseService.delete(id);
    }
}