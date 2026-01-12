package com.example.task1.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.task1.Entity.Todo;
import com.example.task1.Repository.TodoRepository;

@Service
public class TodoService {

    private final TodoRepository repo;

    public TodoService(TodoRepository repo) {
        this.repo = repo;
    }

    public List<Todo> getAll() {
        return repo.findAll();
    }

    public Todo create(Todo todo) {
        return repo.save(todo);
    }

    public Todo update(Long id, Todo updated) {
        Todo t = repo.findById(id).orElseThrow();
        t.setTask(updated.getTask());
        t.setCompleted(updated.isCompleted());
        t.setDueDate(updated.getDueDate());
        t.setPriority(updated.getPriority());
        return repo.save(t);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public void deleteAll() {
        repo.deleteAll();
    }
}
