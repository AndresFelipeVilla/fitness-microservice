package com.fitness.iaservice.service;

import com.fitness.iaservice.dto.RecommendationRequest;
import com.fitness.iaservice.dto.RecommendationResponse;
import com.fitness.iaservice.mapper.RecommendationMapper;
import com.fitness.iaservice.model.Recommendation;
import com.fitness.iaservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class RecommendationService implements IRecommendationService {

    private final RecommendationRepository recommendationRepository;
    private final RecommendationMapper recommendationMapper;

    @Override
    public RecommendationResponse savedRecommendation(RecommendationRequest request) {
        Recommendation recommendationModel = recommendationMapper.toRecommendation(request);
        Recommendation savedRecommendation = recommendationRepository.save(recommendationModel);
        return recommendationMapper.toResponse(savedRecommendation);
    }

    @Override
    public List<RecommendationResponse> getUserRecommendations(String userId) {
        List<Recommendation> recommendations = recommendationRepository.findByUserId(userId);
        return recommendations.stream().map(recommendationMapper::toResponse).toList();
    }

    @Override
    public RecommendationResponse getActivityRecommendation(String activityId) {
        Recommendation recommendation = recommendationRepository.findByActivityId(activityId)
                .orElseThrow(()-> new RuntimeException("No recommendation Found for this activity: " + activityId));
        return recommendationMapper.toResponse(recommendation);
    }
}
