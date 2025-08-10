package com.fitnesss.activityservice.service;

import com.fitnesss.activityservice.config.RabbitMqConfig;
import com.fitnesss.activityservice.model.Activity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityNotificationService implements IActivityNotificationService{

    private final RabbitMqConfig rabbitMqConfig;
    private final RabbitTemplate rabbitTemplate;

    @Override
    public void sendActivityNotification(Activity activity) {
        log.info("Attempting to send activity notification for ID: {}", activity.getId());
        try {
            rabbitTemplate.convertAndSend(rabbitMqConfig.getExchangeName(), rabbitMqConfig.getRoutingKey(), activity);
            log.info("Activity notification sent successfully for ID: {}", activity.getId());
        } catch (Exception e) {
            log.error("AMQP Error sending notification for activity ID {}: {}",
                    activity.getId(), e.getMessage(), e);
        }
    }


}
