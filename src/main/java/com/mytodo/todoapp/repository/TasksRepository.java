package com.mytodo.todoapp.repository;

import com.mytodo.todoapp.model.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface TasksRepository extends JpaRepository<Tasks , Long> {

}
