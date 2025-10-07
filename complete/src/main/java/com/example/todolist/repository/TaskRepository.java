package com.example.todolist.repository;

import com.example.todolist.model.Task;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TaskRepository {

    private final Map<Long, Task> taskStorage = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public List<Task> findAll() {
        return new ArrayList<>(taskStorage.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(taskStorage.get(id));
    }

    public Task save(Task task) {
        if (task.getId() == null) {
            task.setId(idCounter.incrementAndGet());
        }
        taskStorage.put(task.getId(), task);
        return task;
    }

    public void deleteById(Long id) {
        taskStorage.remove(id);
    }

    public void clear() {
        taskStorage.clear();
    }
}
