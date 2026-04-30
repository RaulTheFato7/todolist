package com.raulthefato.todolist.services;

import com.raulthefato.todolist.dto.TasksDTO;
import com.raulthefato.todolist.entity.Tasks;
import com.raulthefato.todolist.repositories.TasksRepository;
import com.raulthefato.todolist.services.exceptions.DatabaseException;
import com.raulthefato.todolist.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class TasksService {

    @Autowired
    private TasksRepository tasksRepository;

    @Transactional(readOnly = true)
    public Page<TasksDTO> findAllPaged(Pageable pageable) {
        Page<Tasks> page = tasksRepository.findAll(pageable);
        return page.map(TasksDTO::new);
    }
    @Transactional(readOnly = true)
    public TasksDTO tasksById(Long id) {
        Optional<Tasks> obj = tasksRepository.findById(id);
        Tasks entity = obj.orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        return new TasksDTO(entity);
    }
    @Transactional
    public TasksDTO insert(TasksDTO dto) {
        Tasks entity = new Tasks();
        copyDtoToEntity(dto, entity);
        entity = tasksRepository.save(entity);
        return new TasksDTO(entity);
    }
    @Transactional
    public TasksDTO update(Long id, TasksDTO dto) {
        try {
            Tasks entity = tasksRepository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            entity = tasksRepository.save(entity);
            return new TasksDTO(entity);
        }
        catch (EntityNotFoundException e ) {
            throw  new ResourceNotFoundException("ID not found");
        }
    }
    public void delete(Long id) {
        if (!tasksRepository.existsById(id)) {
            throw new ResourceNotFoundException("Resource not found");
        }
        try {
            tasksRepository.deleteById(id);
        }
        catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Referential integrity failure");
        }
    }


    private void copyDtoToEntity(TasksDTO dto, Tasks entity) {
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setFinished(dto.getFinished());
    }
}
