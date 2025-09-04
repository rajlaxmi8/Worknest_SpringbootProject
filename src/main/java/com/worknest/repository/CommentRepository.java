package com.worknest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.worknest.model.Comment;
import java.util.List;
public interface CommentRepository extends org.springframework.data.jpa.repository.JpaRepository<Comment, Long> {
    List<Comment> findByTask_TaskIdOrderByCreatedAtAsc(Long taskId);
}
