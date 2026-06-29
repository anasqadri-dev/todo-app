package com.anasqadri_dev.todo_app.services;

import com.anasqadri_dev.todo_app.models.TaskModel;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    List<TaskModel> getAllTasks();

    void createTask(String title);

    void deleteTask(UUID id);

    void toggleTask(UUID id);
}