package com.TaskManagerAssignment.TaskManagerApp.repository;

import com.TaskManagerAssignment.TaskManagerApp.entity.TaskItem;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<TaskItem, UUID> {
    List<TaskItem> findAllByOwnerIdOrderByUpdatedAtDesc(UUID ownerId);

    Optional<TaskItem> findByIdAndOwnerId(UUID id, UUID ownerId);
}