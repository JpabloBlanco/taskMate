
package com.taskmate.task_service.infrastructure.mapper;
import com.taskmate.task_service.domain.model.Task;
import com.taskmate.task_service.infrastructure.adapter.out.jpa.TaskJpaEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 *
 * @author Juan Pablo Blanco Vasquez Y Cipa :)
 */


@Component
public class TaskMapper {

    public Task toDomain(TaskJpaEntity e) {
        if (e == null) return null;
        Task.Priority priority = Task.Priority.valueOf(e.getPriority());
        Task.Status status = Task.Status.valueOf(e.getStatus());
        return new Task(
            e.getId(),
            e.getTitle(),
            e.getDescription(),
            priority,
            status,
            e.getDueDate()
        );
    }

    public TaskJpaEntity toEntity(Task t) {
        if (t == null) return null;
        TaskJpaEntity e = new TaskJpaEntity();
        e.setId(t.getId());
        e.setTitle(t.getTitle());
        e.setDescription(t.getDescription());
        e.setPriority(t.getPriority().name());
        e.setStatus(t.getStatus().name());
        e.setDueDate(t.getDueDate());
        e.setCreatedAt(t.getCreatedAt());
        e.setUpdatedAt(t.getUpdatedAt());
        return e;
    }
}
