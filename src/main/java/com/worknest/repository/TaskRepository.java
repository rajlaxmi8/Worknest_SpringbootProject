package com.worknest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.worknest.model.Task;
import com.worknest.model.User;
import java.util.List;
public interface TaskRepository extends org.springframework.data.jpa.repository.JpaRepository<Task, Long> {
    Task findBySlug(String slug);
    java.util.List<Task> findByAssignedUser(User user);
}
