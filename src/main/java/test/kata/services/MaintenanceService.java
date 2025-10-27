package test.kata.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import test.kata.entities.Maintenance;
import test.kata.entities.Property;
import test.kata.repositories.MaintenanceRepository;
import test.kata.repositories.PropertyRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MaintenanceService {

    @Autowired MaintenanceRepository maintenanceRepository;
    @Autowired PropertyRepository propertyRepository;

    public Maintenance create(Long propertyId, Maintenance maintenance) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new IllegalArgumentException("Property not found: " + propertyId));
        maintenance.setProperty(property);
        Maintenance saved = maintenanceRepository.save(maintenance);
        property.getMaintenanceTasks().add(saved);
        propertyRepository.save(property);
        return saved;
    }

    public Maintenance update(Long id, Maintenance maintenance) {
        return maintenanceRepository.findById(id).map(existing -> {
            existing.setDescription(maintenance.getDescription());
            existing.setStatus(maintenance.getStatus());
            existing.setScheduledDate(maintenance.getScheduledDate());
            return maintenanceRepository.save(existing);
        }).orElseThrow(() -> new IllegalArgumentException("Maintenance not found: " + id));
    }

    public Optional<Maintenance> findById(Long id) {
        return maintenanceRepository.findById(id);
    }

    public List<Maintenance> findAllForProperty(Long propertyId) {
        return maintenanceRepository.findByPropertyId(propertyId);
    }

    public void delete(Long id) {
        maintenanceRepository.deleteById(id);
    }
}
