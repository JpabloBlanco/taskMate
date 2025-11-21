
package com.taskmate.task_service.infrastructure.adapter.out.jpa;


import org.springframework.data.jpa.repository.JpaRepository;


/**
 *
 * @author ASUS
 */
public interface SpringDataTaskRepository extends JpaRepository<TaskJpaEntity, Long> {
    // se pueden agregar queries personalizadas luego...
}
