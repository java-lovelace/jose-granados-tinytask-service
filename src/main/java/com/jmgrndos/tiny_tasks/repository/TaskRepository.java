package com.jmgrndos.tiny_tasks.repository;

import com.jmgrndos.tiny_tasks.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {
}
