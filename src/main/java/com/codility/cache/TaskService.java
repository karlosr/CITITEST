package com.codility.cache;

import com.codility.entity.Task;
import com.codility.repository.TaskRepository;
import com.codility.exception.NotExistingTaskException;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Cacheable(value = "tasks", key = "#id", unless = "#result == null")
    public Task findBy(UUID id) {
        System.out.println("TaskService.findBy llamado con ID: " + id);
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null) {
            System.out.println("Task no encontrado para ID: " + id);
            throw new NotExistingTaskException(id);
        }
        System.out.println("Task encontrado: " + task.getAuthor());
        return task;
    }

    @CachePut(value = "tasks", key = "#task.id")
    public Task update(Task task) {
        System.out.println("TaskService.update llamado para Task ID: " + task.getId());
        if (!taskRepository.existsById(task.getId())) {
            System.out.println("Task no existe para update, ID: " + task.getId());
            throw new NotExistingTaskException(task.getId());
        }
        Task savedTask = taskRepository.save(task);
        System.out.println("Task actualizado y cache actualizado para ID: " + task.getId());
        return savedTask;
    }

    @CacheEvict(value = "tasks", key = "#id")
    public void deleteBy(UUID id) {
        System.out.println("TaskService.deleteBy llamado para ID: " + id);
        if (!taskRepository.existsById(id)) {
            System.out.println("Task no existe para delete, ID: " + id);
            throw new NotExistingTaskException(id);
        }
        taskRepository.deleteById(id);
        System.out.println("Task eliminado y removido del cache, ID: " + id);
    }
}