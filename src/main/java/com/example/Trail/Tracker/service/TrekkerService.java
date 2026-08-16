package com.example.Trail.Tracker.service;



import com.example.Trail.Tracker.dto.TrekkerRequest;
import com.example.Trail.Tracker.dto.TrekkerResponse;
import com.example.Trail.Tracker.model.Trekker;
import com.example.Trail.Tracker.repository.TrekkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor // Lombok generates a constructor for injected final fields
public class TrekkerService {

    private final TrekkerRepository trekkerRepository;

    public Mono<TrekkerResponse> registerTrekker(TrekkerRequest request) {
        // 1. Convert incoming DTO to Entity
        Trekker trekker = new Trekker();
        trekker.setName(request.getName());
        trekker.setContactNumber(request.getContactNumber());
        trekker.setEmergencyContact(request.getEmergencyContact());
        trekker.setStatus(Trekker.TrekkerStatus.IN_TRANSIT);

        // 2. Save to DB (non-blocking) and map the result to a Response DTO
        return trekkerRepository.save(trekker)
                .map(this::mapToResponse);
    }

    public Mono<TrekkerResponse> getTrekker(String id) {
        return trekkerRepository.findById(id)
                .map(this::mapToResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("Trekker not found")));
        // switchIfEmpty is the reactive equivalent of throwing an exception if an Optional is empty
    }

    // Helper method for clean conversion
    private TrekkerResponse mapToResponse(Trekker trekker) {
        return TrekkerResponse.builder()
                .id(trekker.getId())
                .name(trekker.getName())
                .status(trekker.getStatus())
                .build();
    }
}