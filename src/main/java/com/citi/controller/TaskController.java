package com.citi.controller;

import com.codility.entity.Task;
import com.codility.cache.TaskService;
import com.codility.repository.TaskRepository;
import com.codility.exception.NotExistingTaskException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable UUID id) {
        try {
            Task task = taskService.findBy(id);
            return ResponseEntity.ok(task);
        } catch (NotExistingTaskException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }
    
    @PostMapping("/simple")
    public Task createTaskByParams(@RequestParam String author, @RequestParam String content) {
        Task task = new Task(author, content);
        return taskRepository.save(task);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable UUID id, @RequestBody Task taskDetails) {
        try {
            Task existingTask = taskService.findBy(id);
            Task updatedTask = new Task(id, taskDetails.getAuthor(), taskDetails.getContent());
            Task savedTask = taskService.update(updatedTask);
            return ResponseEntity.ok(savedTask);
        } catch (NotExistingTaskException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable UUID id) {
        try {
            taskService.deleteBy(id);
            return ResponseEntity.ok().build();
        } catch (NotExistingTaskException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/by-author")
    public List<Task> getTasksByAuthor(@RequestParam String author) {
        return taskRepository.findByAuthor(author);
    }
    
    @GetMapping("/search")
    public List<Task> searchTasksByContent(@RequestParam String content) {
        return taskRepository.findByContentContaining(content);
    }
    
    @GetMapping("/count")
    public long getTaskCount() {
        return taskRepository.count();
    }
}