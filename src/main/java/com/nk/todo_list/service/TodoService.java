package com.nk.todo_list.service;

import com.nk.todo_list.entity.Task;

import java.util.List;

public interface TodoService {
    List<Task> getAllTasks();
    void createTask(String title);
    void toggleTask(Long id);
    void deleteTaskById(Long id);
}
