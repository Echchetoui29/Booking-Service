package com.example.demo.infrastructure.adapter.out.persistence.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoBookingRepository extends MongoRepository<BookingDocument, String> {
}
