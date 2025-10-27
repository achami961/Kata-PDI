package test.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import test.kata.entities.Property;
import test.kata.repositories.PropertyRepository;
import test.kata.services.PropertyService;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PropertyServiceTest {
    @Mock
    private PropertyRepository propertyRepository;

    @InjectMocks
    private PropertyService propertyService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateProperty() {
        Property property = new Property();
        property.setAddress("123 Main St");
        property.setPropertyType("Residential");
        property.setStatus("Vacant");
        property.setPurchaseDate(LocalDate.of(2020, 1, 1));
        property.setPrice(250000.0);

        when(propertyRepository.save(any(Property.class))).thenReturn(property);

        Property created = propertyService.create(property);

        assertNotNull(created);
        assertEquals("123 Main St", created.getAddress());
        verify(propertyRepository, times(1)).save(property);
    }

    @Test
    void testFindByIdNotFound() {
        when(propertyRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Property> result = propertyService.findById(99L);
        assertTrue(result.isEmpty());
    }
}
