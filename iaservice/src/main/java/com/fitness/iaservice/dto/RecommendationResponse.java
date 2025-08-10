package com.fitness.iaservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class RecommendationResponse {
    private String id;
    private Long userId;
    private String activityId;
    private String activityType;
    private String recommendation;
    private List<String> improvements;
    private List<String> suggestions;
    private List<String> safety;
}
