package com.fitness.iaservice.mapper;

import com.fitness.iaservice.dto.RecommendationRequest;
import com.fitness.iaservice.dto.RecommendationResponse;
import com.fitness.iaservice.model.Recommendation;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RecommendationMapper {

    Recommendation toRecommendation(RecommendationRequest recommendationRequest);
    RecommendationResponse toResponse(Recommendation recommendation);

}
