package com.example.Trail.Tracker.repository;


import com.example.Trail.Tracker.model.CheckIn;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface CheckInRepository extends ReactiveMongoRepository<CheckIn, String> {

    // Quickly find all check-ins for a specific hill
    Flux<CheckIn> findBySegmentIdOrderByCheckInTimeDesc(String segmentId);
}