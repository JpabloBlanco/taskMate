
package com.taskmate.task_service.application.service;
import com.taskmate.task_service.application.usecase.CreateTaskUseCase;
import com.taskmate.task_service.domain.model.Task;
import com.taskmate.task_service.domain.repository.TaskRepository;

/**
 *
 * @author 
 */

public class CreateTaskService implements CreateTaskUseCase {

    private final TaskRepository taskRepository;

    public CreateTaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task create(Task task) {
        // validaciones de aplicación si fuese necesario
        return taskRepository.save(task);
    }
}
