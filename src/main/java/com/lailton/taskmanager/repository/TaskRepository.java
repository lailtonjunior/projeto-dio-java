package com.lailton.taskmanager.repository;

import com.lailton.taskmanager.entity.Task;
import com.lailton.taskmanager.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);
}
