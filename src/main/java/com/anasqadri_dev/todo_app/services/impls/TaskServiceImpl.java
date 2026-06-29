package com.anasqadri_dev.todo_app.services.impls;

import com.anasqadri_dev.todo_app.models.TaskModel;
import com.anasqadri_dev.todo_app.repositories.TaskRepository;
import com.anasqadri_dev.todo_app.services.TaskService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    @Override
    public List<TaskModel> getAllTasks() {
        return taskRepository.findAll();
    }
    @Override
    public void createTask(String title) {
        TaskModel taskModel = new TaskModel();
        taskModel.setTitle(title);
        taskModel.setIsCompleted(false);
        taskRepository.save(taskModel);
    }

    @Override
    public void deleteTask(UUID id) {
        taskRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void toggleTask(UUID id) {
        TaskModel taskById = taskRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task Not Found"));
        taskById.setIsCompleted(!taskById.getIsCompleted());
        taskRepository.save(taskById);
    }
}