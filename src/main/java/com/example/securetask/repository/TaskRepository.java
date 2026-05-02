package com.example.securetask.repository;

import com.example.securetask.entity.Task;
import com.example.securetask.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
}
