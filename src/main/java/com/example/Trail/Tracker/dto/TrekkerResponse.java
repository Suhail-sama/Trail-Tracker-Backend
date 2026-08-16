package com.example.Trail.Tracker.dto;


import com.example.Trail.Tracker.model.Trekker;
import lombok.Builder;
import lombok.Data;

@Data
@Builder // Builder pattern makes it easy to map from the Entity to this DTO
public class TrekkerResponse {
    private String id;
    private String name;
    private Trekker.TrekkerStatus status;
}