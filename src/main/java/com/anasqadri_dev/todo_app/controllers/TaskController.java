package com.anasqadri_dev.todo_app.controllers;

import com.anasqadri_dev.todo_app.models.TaskModel;
import com.anasqadri_dev.todo_app.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

//@RestController
@Controller
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/")
    public String getTasks(Model model){
        List<TaskModel> tasks = taskService.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }

    @PostMapping("/")
    public String createTask(@RequestParam String title){
        taskService.createTask(title);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable UUID id){
        taskService.deleteTask(id);
        return "redirect:/";
    }
    @GetMapping("/toggle/{id}")
    public String toggleTask(@PathVariable UUID id){
        taskService.toggleTask(id);
        return "redirect:/";
    }

}
