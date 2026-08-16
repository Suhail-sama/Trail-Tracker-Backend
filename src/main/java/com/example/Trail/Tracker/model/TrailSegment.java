package com.example.Trail.Tracker.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "trail_segments")
public class TrailSegment {

    @Id
    private String id;

    private String name; // e.g., "Hill 1 to Hill 2"
    private int elevationGain;
    private Difficulty difficulty;
    private boolean isOpen;

    public enum Difficulty {
        MODERATE, HARD, EXPERT
    }
}