package test.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import test.kata.entities.Property;
import test.kata.entities.Tenant;
import test.kata.repositories.PropertyRepository;
import test.kata.repositories.TenantRepository;
import test.kata.services.TenantService;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class TenantServiceTest {

        @Mock
        private TenantRepository tenantRepository;

        @Mock
        private PropertyRepository propertyRepository;

        @InjectMocks
        private TenantService tenantService;

        @BeforeEach
        void setup() {
            MockitoAnnotations.openMocks(this);
        }

        @Test
        void testCreateTenantForProperty() {
            Property property = new Property();
            property.setId(1L);
            Tenant tenant = new Tenant();
            tenant.setName("John Doe");
            tenant.setContactInfo("john@example.com");

            when(propertyRepository.findById(1L)).thenReturn(Optional.of(property));
            when(tenantRepository.save(any(Tenant.class))).thenReturn(tenant);

            Tenant created = tenantService.create(1L, tenant);

            assertNotNull(created);
            assertEquals("John Doe", created.getName());
            verify(tenantRepository, times(1)).save(tenant);
        }
}

