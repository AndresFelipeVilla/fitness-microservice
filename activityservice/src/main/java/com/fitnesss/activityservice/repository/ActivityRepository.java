package com.fitnesss.activityservice.repository;

import com.fitnesss.activityservice.model.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.function.LongFunction;

@Repository
public interface ActivityRepository extends MongoRepository<Activity, String> {
    List<Activity> findAllByUserId(String userId);
}
