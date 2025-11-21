
package com.taskmate.task_service.domain.repository;


import com.taskmate.task_service.domain.model.Task;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Juan pablo Blanco Vasquez y Cipa :)
 */

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(Long id);
    List<Task> findAll();
    void deleteById(Long id);
}
