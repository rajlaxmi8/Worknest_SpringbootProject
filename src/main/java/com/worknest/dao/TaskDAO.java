package com.worknest.dao;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.worknest.model.Task;
import com.worknest.model.User;
import com.worknest.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
public class TaskDAO {
    @Autowired
    private TaskRepository repo;

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void save(Task t){ repo.save(t); }

    public Task findBySlug(String slug){ return repo.findBySlug(slug); }

    public Task findById(Long id){ return repo.findById(id).orElse(null); }

    public List<Task> findAll(){ return repo.findAll(); }

    public List<Task> findByUser(User u){
        TypedQuery<Task> q = em.createQuery("select distinct t from Task t left join t.assignees a where t.assignedUser = :u or a = :u", Task.class);
        q.setParameter("u", u);
        return q.getResultList();
    }

    @Transactional
    public void update(Task t){ repo.save(t); }

    @Transactional
    public void reassignTask(Long taskId, Long newUserId){
        Task t = repo.findById(taskId).orElse(null);
        if(t != null){
            User u = em.find(User.class, newUserId);
            if(u != null){
                t.setAssignedUser(u);
                repo.save(t);
            }
        }
    }
}
