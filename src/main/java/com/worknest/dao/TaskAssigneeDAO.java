package com.worknest.dao;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.worknest.model.Task;
import com.worknest.model.User;
import com.worknest.repository.UserRepository;
import com.worknest.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Repository
public class TaskAssigneeDAO {
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private TaskRepository taskRepo;

    @Transactional
    public void setAssignees(Task task, java.util.List<Long> userIds){
        Task t = taskRepo.findById(task.getTaskId()).orElse(task);
        java.util.List<User> users = userRepo.findAllById(userIds);
        t.setAssignees(new java.util.LinkedHashSet<>(users));
        taskRepo.save(t);
    }

    public java.util.List<User> getAssignees(Task task){
        Task t = taskRepo.findById(task.getTaskId()).orElse(task);
        return new java.util.ArrayList<>(t.getAssignees());
    }
}
