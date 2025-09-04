package com.worknest.service;
import java.util.List;
import com.worknest.dao.TaskAssigneeDAO;
import com.worknest.model.Task;
import com.worknest.model.User;
import java.util.List;
@org.springframework.stereotype.Service
public class TaskAssigneeService {
    @org.springframework.beans.factory.annotation.Autowired
    private TaskAssigneeDAO dao;
    public void setAssignees(Task t, List<Long> ids) { dao.setAssignees(t, ids); }
    public List<User> getAssignees(Task t) { return dao.getAssignees(t); }
}
