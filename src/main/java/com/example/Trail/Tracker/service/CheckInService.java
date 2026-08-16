package com.example.Trail.Tracker.service;

import com.example.Trail.Tracker.dto.CheckInRequest;
import com.example.Trail.Tracker.model.CheckIn;
import com.example.Trail.Tracker.repository.CheckInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CheckInService {

    private final CheckInRepository checkInRepository;

    // Create a reactive broadcaster that multiple frontend dashboards can subscribe to
    // Replace the old multicast() sink with this:
    private final Sinks.Many<CheckIn> checkInSink = Sinks.many().replay().latest();

    public Mono<CheckIn> recordCheckIn(CheckInRequest request) {
        CheckIn checkIn = new CheckIn();
        checkIn.setTrekkerId(request.getTrekkerId());
        checkIn.setSegmentId(request.getSegmentId());
        checkIn.setSegmentName("Checkpoint " + request.getSegmentId());
        checkIn.setCheckInTime(LocalDateTime.now());

        // Save to DB, then immediately broadcast the saved object to the live stream
        return checkInRepository.save(checkIn)
                .doOnSuccess(savedCheckIn -> checkInSink.tryEmitNext(savedCheckIn));
    }

    // Standard static fetch
    public Flux<CheckIn> getCheckInsForSegment(String segmentId) {
        return checkInRepository.findBySegmentIdOrderByCheckInTimeDesc(segmentId);
    }

    // The Streaming fix: Combine the old database history with the live infinite stream
    public Flux<CheckIn> streamLiveCheckIns(String segmentId) {
        return getCheckInsForSegment(segmentId)
                .mergeWith( // <-- Changed from concatWith
                        checkInSink.asFlux()
                                .filter(c -> c.getSegmentId().equals(segmentId))
                );
    }
}