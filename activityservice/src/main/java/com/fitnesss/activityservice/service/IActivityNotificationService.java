package com.fitnesss.activityservice.service;

import com.fitnesss.activityservice.dto.ActivityResponse;
import com.fitnesss.activityservice.model.Activity;

public interface IActivityNotificationService {

    void sendActivityNotification(Activity activity);
}


