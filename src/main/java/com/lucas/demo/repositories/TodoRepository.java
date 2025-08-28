package com.lucas.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lucas.demo.entities.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long>{
    
}
