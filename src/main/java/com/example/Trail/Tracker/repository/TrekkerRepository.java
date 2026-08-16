package com.example.Trail.Tracker.repository;

import com.example.Trail.Tracker.model.Trekker;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface TrekkerRepository extends ReactiveMongoRepository<Trekker, String> {

    // Spring Data automatically implements this based on the method name!
    Flux<Trekker> findByStatus(Trekker.TrekkerStatus status);
}