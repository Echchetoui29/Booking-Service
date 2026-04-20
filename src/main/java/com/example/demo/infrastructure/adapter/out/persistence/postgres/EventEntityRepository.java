package com.example.demo.infrastructure.adapter.out.persistence.postgres;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface EventEntityRepository extends JpaRepository<EventEntity, Long> {
    List<EventEntity> findByAggregateIdOrderByIdAsc(UUID aggregateId);
}
