package com.firstclub.membership.repo;
import com.firstclub.membership.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepo extends JpaRepository<User, Long> {}
