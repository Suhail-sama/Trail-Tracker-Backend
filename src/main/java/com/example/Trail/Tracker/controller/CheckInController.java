package com.example.Trail.Tracker.controller;

import com.example.Trail.Tracker.dto.CheckInRequest;
import com.example.Trail.Tracker.model.CheckIn;
import com.example.Trail.Tracker.service.CheckInService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/checkins")
@RequiredArgsConstructor
public class CheckInController {

    private final CheckInService checkInService;

    // Standard REST call for a hiker to check in
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<CheckIn> recordCheckIn(@Valid @RequestBody CheckInRequest request) {
        return checkInService.recordCheckIn(request);
    }

    // Standard REST call to fetch historical check-ins for a segment
    @GetMapping("/history/{segmentId}")
    public Flux<CheckIn> getCheckInHistory(@PathVariable String segmentId) {
        return checkInService.getCheckInsForSegment(segmentId);
    }

    
    @CrossOrigin(origins = "http://localhost:4200") // Force CORS explicitly
    @GetMapping(value = "/stream/{segmentId}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<CheckIn>> streamCheckIns(@PathVariable String segmentId) {

        return checkInService.streamLiveCheckIns(segmentId)
                .map(checkIn -> ServerSentEvent.<CheckIn>builder()
                        .data(checkIn)
                        .build());
    }

    /*
     * The Reactive Streaming Endpoint.
     * By setting produces = MediaType.TEXT_EVENT_STREAM_VALUE, we tell the server
     * to keep the connection open and push data to the client as it becomes available.
     *
     * Note: To make this fully live with MongoDB, you would typically use a
     * Capped Collection and the @Tailable annotation on your repository method.
     * For now, this returns the Flux as an event stream.
     */

}