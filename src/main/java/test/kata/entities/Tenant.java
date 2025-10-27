package test.kata.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tenants")
public class Tenant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String contactInfo;
    private LocalDate leaseTermStart;
    private LocalDate leaseTermEnd;
    private String rentalPaymentStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_id")
    private Property property;

    public Tenant(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public LocalDate getLeaseTermStart() {
        return leaseTermStart;
    }

    public void setLeaseTermStart(LocalDate leaseTermStart) {
        this.leaseTermStart = leaseTermStart;
    }

    public LocalDate getLeaseTermEnd() {
        return leaseTermEnd;
    }

    public void setLeaseTermEnd(LocalDate leaseTermEnd) {
        this.leaseTermEnd = leaseTermEnd;
    }

    public String getRentalPaymentStatus() {
        return rentalPaymentStatus;
    }

    public void setRentalPaymentStatus(String rentalPaymentStatus) {
        this.rentalPaymentStatus = rentalPaymentStatus;
    }

    public Property getProperty() {
        return property;
    }

    public void setProperty(Property property) {
        this.property = property;
    }
}