package com.example.Trail.Tracker.repository;


import com.example.Trail.Tracker.model.TrailSegment;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrailSegmentRepository extends ReactiveMongoRepository<TrailSegment, String> {
}