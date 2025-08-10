package com.fitnesss.activityservice.service;

import com.fitnesss.activityservice.config.RabbitMqConfig;
import com.fitnesss.activityservice.dto.ActivityRequest;
import com.fitnesss.activityservice.dto.ActivityResponse;
import com.fitnesss.activityservice.mapper.ActivityMapper;
import com.fitnesss.activityservice.model.Activity;
import com.fitnesss.activityservice.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService implements IActivityService{

    private final ActivityRepository activityRepository;
    private final ActivityMapper activityMapper;
    private final UserValidationService userValidationService;
    private final IActivityNotificationService activityNotificationService;


    @Override
    public ActivityResponse trackActivity(ActivityRequest request) {
        if(!userValidationService.existByUserId(request.getUserId())){
            throw new RuntimeException("Invalid user: " + request.getUserId());
        }
        Activity activityModel = activityMapper.toActivity(request);
        Activity savedActivity = activityRepository.save(activityModel);
        activityNotificationService.sendActivityNotification(savedActivity);
        return activityMapper.toResponse(savedActivity);
    }

    @Override
    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activities = activityRepository.findAllByUserId(userId);
        return activities.stream().map(activityMapper::toResponse).toList();
    }

    @Override
    public ActivityResponse getActivity(String activityId) {
        Activity activityModel = activityRepository.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found"));
        return activityMapper.toResponse(activityModel);
    }


}
