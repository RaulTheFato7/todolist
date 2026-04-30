package com.raulthefato.todolist.controllers;

import com.raulthefato.todolist.dto.TasksDTO;
import com.raulthefato.todolist.services.TasksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/tasks")
public class TasksController {

    @Autowired
    private TasksService tasksService;

    @GetMapping
    public ResponseEntity<Page<TasksDTO>> findAllPaged(Pageable pageable) {
        Page<TasksDTO> page = tasksService.findAllPaged(pageable);
        return  ResponseEntity.ok().body(page);
    }
    @GetMapping(value = "/{id}")
    public ResponseEntity<TasksDTO> tasksByid(@PathVariable Long id) {
        TasksDTO dto = tasksService.tasksById(id);
        return ResponseEntity.ok().body(dto);
    }
    @PostMapping
    public ResponseEntity<TasksDTO> insert(@RequestBody TasksDTO dto) {
        dto = tasksService.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }
    @PutMapping(value = "/{id}")
    public ResponseEntity<TasksDTO> update(@PathVariable Long id, @RequestBody TasksDTO dto){
        dto = tasksService.update(id, dto);
        return ResponseEntity.ok().body(dto);
    }
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<TasksDTO> delete(@PathVariable Long id){
        tasksService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
