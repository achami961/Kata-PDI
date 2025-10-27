package test.kata.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import test.kata.entities.Property;
import test.kata.entities.Tenant;
import test.kata.repositories.PropertyRepository;
import test.kata.repositories.TenantRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional

public class TenantService {

    @Autowired TenantRepository tenantRepository;
    @Autowired PropertyRepository propertyRepository;


    public Tenant create(Long propertyId, Tenant tenant) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new IllegalArgumentException("Property not found: " + propertyId));
        tenant.setProperty(property);
        Tenant saved = tenantRepository.save(tenant);
        property.getTenants().add(saved);
        propertyRepository.save(property);
        return saved;
    }

    public Tenant update(Long id, Tenant tenant) {
        return tenantRepository.findById(id).map(existing -> {
            existing.setName(tenant.getName());
            existing.setContactInfo(tenant.getContactInfo());
            existing.setLeaseTermStart(tenant.getLeaseTermStart());
            existing.setLeaseTermEnd(tenant.getLeaseTermEnd());
            existing.setRentalPaymentStatus(tenant.getRentalPaymentStatus());
            return tenantRepository.save(existing);
        }).orElseThrow(() -> new IllegalArgumentException("Tenant not found: " + id));
    }

    @Transactional(readOnly = true)
    public Optional<Tenant> findById(Long id) {
        return tenantRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Tenant> findAllForProperty(Long propertyId) {
        return tenantRepository.findByPropertyId(propertyId);
    }

    public void delete(Long id) {
        tenantRepository.deleteById(id);
    }
}
