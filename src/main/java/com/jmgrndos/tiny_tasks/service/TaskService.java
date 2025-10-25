package com.jmgrndos.tiny_tasks.service;

import com.jmgrndos.tiny_tasks.model.Task;

import java.util.List;

public interface TaskService{

    List<Task> getAllTasks();
    Task createTask(Task task);
    Task toggleCompleted(int id);
    void deleteTask(int id);

}
