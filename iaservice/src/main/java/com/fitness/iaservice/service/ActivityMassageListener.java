package com.fitness.iaservice.service;

import com.fitness.iaservice.config.RabbitMqConfig;
import com.fitness.iaservice.model.Activity;
import com.fitness.iaservice.model.Recommendation;
import com.fitness.iaservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityMassageListener {

    private final ActivityAIService iaService;
    private final RecommendationRepository recommendationRepository;

    @RabbitListener(queues = RabbitMqConfig.QUEUE_NAME_ACTIVITY)
    public void processActivity(Activity activity){
        log.info("Received activity for processing: {}", activity.getId());
        //log.info("Generated Recommendation: {}", iaService.generateRecommendation(activity));
        Recommendation recommendation =  iaService.generateRecommendation(activity);
        recommendationRepository.save(recommendation);
    }

}
