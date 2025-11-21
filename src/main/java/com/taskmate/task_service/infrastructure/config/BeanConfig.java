
package com.taskmate.task_service.infrastructure.config;
import com.taskmate.task_service.application.service.CreateTaskService;
import com.taskmate.task_service.application.usecase.CreateTaskUseCase;
import com.taskmate.task_service.domain.repository.TaskRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author Juan Pablo Blanco Vasquez Y Cipa :)
 */


@Configuration
public class BeanConfig {

    @Bean
    public CreateTaskUseCase createTaskUseCase(TaskRepository taskRepository) {
        return new CreateTaskService(taskRepository);
    }

    // Otros beans si se requieren
}

