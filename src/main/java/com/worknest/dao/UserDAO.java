package com.worknest.dao;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.worknest.model.User;
import com.worknest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Repository
public class UserDAO {
    @Autowired
    private UserRepository repo;

    @Transactional
    public void save(User u){ repo.save(u); }

    @Transactional
    public void update(User u){ repo.save(u); }

    @Transactional
    public void delete(Long id){ repo.deleteById(id); }

    public User findById(Long id){ return repo.findById(id).orElse(null); }

    public User findByEmail(String email){ return repo.findByEmail(email); }

    public List<User> findAll(){ return repo.findAll(); }
}
