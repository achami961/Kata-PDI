package test.kata.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import test.kata.entities.Property;
import test.kata.repositories.PropertyRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PropertyService {

    @Autowired
    PropertyRepository propertyRepository;

    public Property create(Property property) {
        // Ensure tenants/maintenance lists have property set if provided
        if (property.getTenants() != null) {
            property.getTenants().forEach(t -> t.setProperty(property));
        }
        if (property.getMaintenanceTasks() != null) {
            property.getMaintenanceTasks().forEach(m -> m.setProperty(property));
        }
        return propertyRepository.save(property);
    }

    public Property update(Long id, Property updated) {
        return propertyRepository.findById(id).map(existing -> {
            existing.setAddress(updated.getAddress());
            existing.setPropertyType(updated.getPropertyType());
            existing.setStatus(updated.getStatus());
            existing.setPurchaseDate(updated.getPurchaseDate());
            existing.setPrice(updated.getPrice());
            // Note: tenants/maintenance are managed via their own endpoints
            return propertyRepository.save(existing);
        }).orElseThrow(() -> new IllegalArgumentException("Property not found: " + id));
    }

    public Optional<Property> findById(Long id) {
        return propertyRepository.findById(id);
    }

    public List<Property> findAll() {
        return propertyRepository.findAll();
    }

    public void delete(Long id) {
        propertyRepository.deleteById(id);
    }
}