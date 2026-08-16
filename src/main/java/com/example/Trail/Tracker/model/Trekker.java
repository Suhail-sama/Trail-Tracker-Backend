package com.example.Trail.Tracker.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data // Lombok: Generates Getters, Setters, toString, etc.
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "trekkers")
public class Trekker {

    @Id
    private String id; // MongoDB uses String for ObjectIds

    private String name;
    private String contactNumber;
    private String emergencyContact;
    private TrekkerStatus status;

    public enum TrekkerStatus {
        IN_TRANSIT, RESTING, COMPLETED, SOS
    }
}