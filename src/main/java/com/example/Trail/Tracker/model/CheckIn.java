package com.example.Trail.Tracker.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "check_ins")
public class CheckIn {

    @Id
    private String id;

    private String trekkerId;
    private String segmentId;
    private String segmentName; // Denormalized for faster UI rendering without an extra query
    private LocalDateTime checkInTime;
}