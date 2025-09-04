package com.worknest.dao;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.worknest.model.Comment;
import com.worknest.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Repository
public class CommentDAO {
    @Autowired
    private CommentRepository repo;

    @Transactional
    public void save(Comment c){ repo.save(c); }

    public List<Comment> findByTaskId(Long taskId){ return repo.findByTask_TaskIdOrderByCreatedAtAsc(taskId); }
}
