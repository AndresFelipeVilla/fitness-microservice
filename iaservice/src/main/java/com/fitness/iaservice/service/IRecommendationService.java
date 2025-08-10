package com.fitness.iaservice.service;

import com.fitness.iaservice.dto.RecommendationRequest;
import com.fitness.iaservice.dto.RecommendationResponse;
import com.fitness.iaservice.model.Recommendation;

import java.util.List;
import java.util.Optional;

public interface IRecommendationService {

    RecommendationResponse savedRecommendation(RecommendationRequest request);

    List<RecommendationResponse> getUserRecommendations(String userId);

    RecommendationResponse getActivityRecommendation(String activityId);
}
