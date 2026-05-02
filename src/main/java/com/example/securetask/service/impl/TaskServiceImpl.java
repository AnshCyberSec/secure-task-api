package com.example.securetask.service.impl;

import com.example.securetask.dto.request.TaskRequest;
import com.example.securetask.dto.response.TaskResponse;
import com.example.securetask.entity.Task;
import com.example.securetask.entity.User;
import com.example.securetask.repository.TaskRepository;
import com.example.securetask.repository.UserRepository;
import com.example.securetask.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    //  CURRENT USER NIKAALNA (VERY IMPORTANT)
    private User getCurrentUser() {
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    //  CREATE TASK
    @Override
    public TaskResponse createTask(TaskRequest request) {

        User user = getCurrentUser();

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .completed(false)
                .user(user)
                .build();

        Task savedTask = taskRepository.save(task);

        return mapToResponse(savedTask);
    }

    //  GET MY TASKS
    @Override
    public List<TaskResponse> getMyTasks() {

        User user = getCurrentUser();

        return taskRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    //  DELETE TASK
    @Override
    public void deleteTask(Long taskId) {

        User user = getCurrentUser();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        //  SECURITY CHECK
        if (task.getUser().getId() != user.getId()) {
            throw new RuntimeException("Unauthorized");
        }

        taskRepository.delete(task);
    }

    //  MAPPER
    private TaskResponse mapToResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .completed(task.isCompleted())
                .build();
    }
}