package com.example.securetask.service;

import com.example.securetask.dto.request.TaskRequest;
import com.example.securetask.dto.response.TaskResponse;

import java.util.List;

public interface TaskService {

    TaskResponse createTask(TaskRequest request);

    List<TaskResponse> getMyTasks();

    void deleteTask(Long taskId);
}