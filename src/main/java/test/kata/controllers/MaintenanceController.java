package test.kata.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import test.kata.entities.Maintenance;
import test.kata.services.MaintenanceService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @PostMapping("/property/{propertyId}")
    public ResponseEntity<Maintenance> createForProperty(@PathVariable Long propertyId, @RequestBody Maintenance maintenance) {
        Maintenance created = maintenanceService.create(propertyId, maintenance);
        return ResponseEntity.created(URI.create("/api/maintenance/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Maintenance> getById(@PathVariable Long id) {
        return maintenanceService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/property/{propertyId}")
    public List<Maintenance> listForProperty(@PathVariable Long propertyId) {
        return maintenanceService.findAllForProperty(propertyId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Maintenance> update(@PathVariable Long id, @RequestBody Maintenance maintenance) {
        try {
            Maintenance updated = maintenanceService.update(id, maintenance);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        maintenanceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
