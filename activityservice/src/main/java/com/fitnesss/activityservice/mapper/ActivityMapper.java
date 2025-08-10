package com.fitnesss.activityservice.mapper;

import com.fitnesss.activityservice.dto.ActivityRequest;
import com.fitnesss.activityservice.dto.ActivityResponse;
import com.fitnesss.activityservice.model.Activity;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ActivityMapper {

    Activity toActivity (ActivityRequest activityRequest);
    ActivityResponse toResponse(Activity activity);
}
