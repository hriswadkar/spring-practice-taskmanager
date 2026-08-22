package com.springpractice.taskmanager.service;

import com.springpractice.taskmanager.Task;
import com.springpractice.taskmanager.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task) {
        logger.info("Creating task with title: {}", task.getTitle());
        Task saved = taskRepository.save(task);
        logger.info("Task created with id: {}", saved.getId());
        return saved;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
