package com.example.demo.infrastructure.adapter.out.persistence.mongo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "bookings_view")
public class BookingDocument {

    @Id
    private String id;
    private String customerId;
    private String serviceType;
    private String address;
    private String providerId;
    private String status;

    public BookingDocument() {
    }

    public BookingDocument(String id, String customerId, String serviceType, String address, String status) {
        this.id = id;
        this.customerId = customerId;
        this.serviceType = serviceType;
        this.address = address;
        this.status = status;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getProviderId() { return providerId; }
    public void setProviderId(String providerId) { this.providerId = providerId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
