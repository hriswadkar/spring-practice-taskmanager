package com.springpractice.taskmanager.repository;

import com.springpractice.taskmanager.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}

