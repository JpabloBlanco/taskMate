
package com.taskmate.task_service.application.usecase;

import com.taskmate.task_service.domain.model.Task;

/**
 *
 * @author Juan Pablo Blanco Vasquez Y Cipa :)
 */

public interface CreateTaskUseCase {
    Task create(Task task);
}
