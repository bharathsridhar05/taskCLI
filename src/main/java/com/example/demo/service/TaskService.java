package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.util.FileUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * @author bharathsridharan
 */

@Service
public class TaskService {
    private final String FILE_PATH = "tasks.json";

    @Autowired
    FileUtil fileUtil;

    public void add(String description) {
        List<Task> tasks = fileUtil.readTasks(FILE_PATH);
        int taskId = tasks.isEmpty() ? 1 : tasks.get(tasks.size() - 1).getId() + 1;

        Task task = new Task();
        task.setId(taskId);
        task.setDescription(description);
        task.setStatus("TODO");
        task.setCreatedAt(LocalDateTime.now());

        tasks.add(task);
        fileUtil.writeTasks(FILE_PATH, tasks);
        System.out.println("New Task Added");
    }

    public void update(int taskId, String newDescription) {
        List<Task> tasks = fileUtil.readTasks(FILE_PATH);
        Optional<Task> optionalTask = tasks.stream().filter(t -> t.getId() == taskId).findFirst();

        if(optionalTask.isPresent()) {
            Task updatedTask = optionalTask.get();
            updatedTask.setDescription(newDescription);
            updatedTask.setUpdatedAt(LocalDateTime.now());
            fileUtil.writeTasks(FILE_PATH, tasks);
            System.out.println("Updated task");
        } else {
            System.out.println("Invalid Task");
        }
    }

    public void delete(int taskId) {
        List<Task> tasks = fileUtil.readTasks(FILE_PATH);
        boolean removed = tasks.removeIf(t -> t.getId() == taskId);

        if(removed) {
            fileUtil.writeTasks(FILE_PATH, tasks);
            System.out.println("Task removed successfully");
        } else {
            System.out.println("Task could not removed");
        }
    }

    public void updateStatus(int taskId, String taskStatus) {
        List<Task> tasks = fileUtil.readTasks(FILE_PATH);
        Optional<Task> optionalTask = tasks.stream().filter(t -> t.getId() == taskId).findFirst();

        if(optionalTask.isPresent()) {
            Task task = optionalTask.get();
            task.setStatus(taskStatus);
            task.setUpdatedAt(LocalDateTime.now());

            fileUtil.writeTasks(FILE_PATH, tasks);
            System.out.println("Task marked as " + taskStatus.toLowerCase().replace("_", " ") + ".");
        } else {
            System.out.println("Task not found.");
        }
    }

    public void listAll() {
        List<Task> tasks = fileUtil.readTasks(FILE_PATH);
        tasks.forEach(this::printTask);
    }

    public void listByStatus(String taskStatus) {
        List<Task> tasks = fileUtil.readTasks(FILE_PATH);
        tasks.stream().filter(task -> Objects.equals(task.getStatus(), taskStatus)).forEach(this::printTask);
    }

    private void printTask(Task task) {
        System.out.println(task.getId() + ": " + task.getDescription() + " [" + task.getStatus() + "]");
    }
}
