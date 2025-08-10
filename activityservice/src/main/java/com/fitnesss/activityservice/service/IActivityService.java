package com.fitnesss.activityservice.service;

import com.fitnesss.activityservice.dto.ActivityRequest;
import com.fitnesss.activityservice.dto.ActivityResponse;

import java.util.List;

public interface IActivityService {

    public ActivityResponse trackActivity(ActivityRequest request);

    List<ActivityResponse> getUserActivities(String userId);

    ActivityResponse getActivity(String activityId);
}
