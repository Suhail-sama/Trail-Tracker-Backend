package com.example.Trail.Tracker.controller;


import com.example.Trail.Tracker.dto.TrekkerRequest;
import com.example.Trail.Tracker.dto.TrekkerResponse;
import com.example.Trail.Tracker.service.TrekkerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/trekkers")
@RequiredArgsConstructor
public class TrekkerController {

    private final TrekkerService trekkerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Returns 201 Created on success
    public Mono<TrekkerResponse> registerTrekker(@Valid @RequestBody TrekkerRequest request) {
        return trekkerService.registerTrekker(request);
    }

    @GetMapping("/{id}")
    public Mono<TrekkerResponse> getTrekker(@PathVariable String id) {
        return trekkerService.getTrekker(id);
    }
}