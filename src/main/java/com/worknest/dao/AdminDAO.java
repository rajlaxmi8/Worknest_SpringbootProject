package com.worknest.dao;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.worknest.model.Admin;
import com.worknest.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Repository
public class AdminDAO {
    @Autowired
    private AdminRepository repo;

    @Transactional
    public void save(Admin admin){ repo.save(admin); }

    public Admin findByEmailAndPassword(String email, String password){
        return repo.findByEmailAndPassword(email, password);
    }
}
