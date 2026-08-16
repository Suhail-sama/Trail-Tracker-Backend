package com.example.Trail.Tracker.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CheckInRequest {

    @NotBlank(message = "Trekker ID cannot be empty")
    private String trekkerId;

    @NotBlank(message = "Segment ID cannot be empty")
    private String segmentId;
}