package com.mytodo.todoapp.service;

import com.mytodo.todoapp.model.Tasks;
import com.mytodo.todoapp.repository.TasksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Component
@Service
public class TasksService {

    @Autowired
    TasksRepository tasksRepo;

    public void saveTask(Tasks task){
        tasksRepo.save(task);
    }

    public List<Tasks> getAllTasks(){
        return tasksRepo.findAll();
    }

    public Optional<Tasks> getTaskById(Long id){
        return tasksRepo.findById(id);
    }

    public void createTask(String title){
        Tasks task = new Tasks();
        task.setTitle(title);
        task.setComplete(false);
        tasksRepo.save(task);
    }

    public Optional<Tasks> updateTasksById(Tasks task , Long id){
        Optional<Tasks> oldtask = getTaskById(id);
        return null;
    }

    public void deleteTask(Long id){
        tasksRepo.deleteById(id);
    }

    public void toggleTasks(Long id) {
        Tasks task = tasksRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("invalid task id"));
        task.setComplete(!task.isComplete());
        tasksRepo.save(task);
    }
}
