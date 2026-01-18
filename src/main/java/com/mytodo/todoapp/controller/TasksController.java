package com.mytodo.todoapp.controller;

import com.mytodo.todoapp.model.Tasks;
import com.mytodo.todoapp.service.TasksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/task")
public class TasksController {

    @Autowired
    TasksService tasksService;

    @GetMapping
    public String getTasks(Model model){
       List<Tasks> allTasks =  tasksService.getAllTasks();
       model.addAttribute("allTasks",allTasks);
        return "task";
    }

    @PostMapping
    public String createNewTask(@RequestParam String title){
        tasksService.createTask(title);
        return "redirect:/task";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id){
        tasksService.deleteTask(id);
        return "redirect:/task";
    }

    @GetMapping("/toggle/{id}")
    public String toggleTask(@PathVariable Long id){
        tasksService.toggleTasks(id);
        return "redirect:/task";
    }
}
