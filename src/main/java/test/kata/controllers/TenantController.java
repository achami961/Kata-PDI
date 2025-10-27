package test.kata.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import test.kata.entities.Tenant;
import test.kata.services.TenantService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    @Autowired TenantService tenantService;

    // Create tenant for a given property
    @PostMapping("/property/{propertyId}")
    public ResponseEntity<Tenant> createForProperty(@PathVariable Long propertyId, @RequestBody Tenant tenant) {
        Tenant created = tenantService.create(propertyId, tenant);
        return ResponseEntity.created(URI.create("/api/tenants/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tenant> getById(@PathVariable Long id) {
        return tenantService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/property/{propertyId}")
    public List<Tenant> listForProperty(@PathVariable Long propertyId) {
        return tenantService.findAllForProperty(propertyId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tenant> update(@PathVariable Long id, @RequestBody Tenant tenant) {
        try {
            Tenant updated = tenantService.update(id, tenant);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tenantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

