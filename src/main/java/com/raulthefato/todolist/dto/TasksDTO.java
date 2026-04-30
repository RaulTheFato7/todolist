package com.raulthefato.todolist.dto;

import com.raulthefato.todolist.entity.Tasks;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TasksDTO {

    private Long id;
    private String name;
    private String description;
    private Boolean finished;

    public TasksDTO(Tasks entity) {
        this.finished = entity.getFinished();
        this.description = entity.getDescription();
        this.name = entity.getName();
        this.id = entity.getId();
    }
}
