package com.javatechie.springboot_mongo_atlas.service;

import com.javatechie.springboot_mongo_atlas.model.Task;
import com.javatechie.springboot_mongo_atlas.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskService {
    @Autowired
    private TaskRepository repository;

    //CRUD Create, Read, Update, Delete
    //CREATE
    public Task addTask(Task task){
        task.setTaskId(UUID.randomUUID().toString().split("-")[0]);
        return repository.save(task);

    }
    //READ
    public List<Task> findAllTasks() {
        return repository.findAll();
    }

    public List<Task> getTaskByAssignee(String assignee){
        return repository.getTaskByAssignee(assignee);
    }

    public Task getTaskByTaskId(String taskId){
        return repository.findById(taskId).get();
    }

    public List<Task> getTaskBySeverity(int severity){
        return repository.findBySeverity(severity);
    }
    public List<Task> getTAskByAssignee(String assignee){
        return repository.getTaskByAssignee(assignee);
    }
    //UPDATE
    public Task updateTask(Task taskRequest){
        //get the existing document from DB
        //populate new value from request to existing object/entity/document
        Task existingTask = repository.findById(taskRequest.getTaskId()).orElse(null);
        if(existingTask != null) {
            existingTask.setDescription(taskRequest.getDescription());
            existingTask.setSeverity(taskRequest.getSeverity());
            existingTask.setAssignee(taskRequest.getAssignee());
            existingTask.setStoryPoint(taskRequest.getStoryPoint());
            return repository.save(existingTask);
        };
        return null;
    }
    public String deleteTask(String taskId){
        repository.deleteById(taskId);
        return taskId+"task deleted from dashboard";
    }

}
