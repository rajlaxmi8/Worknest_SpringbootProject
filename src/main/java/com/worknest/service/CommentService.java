package com.worknest.service;
import java.util.List;
import com.worknest.dao.CommentDAO;
import com.worknest.model.Comment;

@org.springframework.stereotype.Service
public class CommentService {
    @org.springframework.beans.factory.annotation.Autowired
    private CommentDAO dao;
    public void add(Comment c) { dao.save(c); }
    public List<Comment> forTask(Long id) { return dao.findByTaskId(id); }
}
