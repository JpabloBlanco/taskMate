
package com.taskmate.task_service.infrastructure.adapter.in.web;
import com.taskmate.task_service.application.usecase.CreateTaskUseCase;
import com.taskmate.task_service.domain.model.Task;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author Juan Pablo Blanco Vasquez
 */

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;

    public TaskController(CreateTaskUseCase createTaskUseCase) {
        this.createTaskUseCase = createTaskUseCase;
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task task) {
        Task created = createTaskUseCase.create(task);
        return ResponseEntity.ok(created);
    }
}
