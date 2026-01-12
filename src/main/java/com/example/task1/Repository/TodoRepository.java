package com.example.task1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task1.Entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {}
