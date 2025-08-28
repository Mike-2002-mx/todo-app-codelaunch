package com.codelauncher.todoapp.repository;

import com.codelauncher.todoapp.model.Tarea;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TareaRepository extends MongoRepository<Tarea, String> {

}
