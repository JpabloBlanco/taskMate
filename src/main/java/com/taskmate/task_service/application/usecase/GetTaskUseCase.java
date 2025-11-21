
package com.taskmate.task_service.application.usecase;

/**
 *
 * @author ASUS
 */



import com.taskmate.task_service.domain.model.Task;
import java.util.List;
import java.util.Optional;

public interface GetTaskUseCase {
    Optional<Task> findById(Long id);
    List<Task> findAll();
}
