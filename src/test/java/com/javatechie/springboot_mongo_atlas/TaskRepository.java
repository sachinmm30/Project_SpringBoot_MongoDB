package com.javatechie.springboot_mongo_atlas.repository;

import com.javatechie.springboot_mongo_atlas.model.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
public interface TaskRepository extends MongoRepository<Task, String> {
    List<Task> findBySeverity(int severity);
    @Query("{assignee : ?0}")
    List<Task> getTaskByAssignee(String assignee);
}
