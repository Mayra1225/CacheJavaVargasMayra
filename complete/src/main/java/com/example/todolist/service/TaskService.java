package com.example.todolist.service;

import com.example.todolist.model.Task;
import com.example.todolist.repository.TaskRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    @Cacheable("tasks")
    public List<Task> getAllTasks() {
        simulateSlowService();
        return repository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return repository.findById(id);
    }

    @CacheEvict(value = "tasks", allEntries = true)
    public Task createTask(String description) {
        return repository.save(new Task(null, description));
    }

    @CacheEvict(value = "tasks", allEntries = true)
    public Optional<Task> markTaskCompleted(Long id) {
        Optional<Task> taskOpt = repository.findById(id);
        taskOpt.ifPresent(task -> {
            task.setCompleted(true);
            repository.save(task);
        });
        return taskOpt;
    }

    @CacheEvict(value = "tasks", allEntries = true)
    public boolean deleteTask(Long id) {
        if (repository.findById(id).isPresent()) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    private void simulateSlowService() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
