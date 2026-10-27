package com.plotnestin.auth.repository;

import com.plotnestin.auth.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);

    // Is email se koi user pehle se hai ya nahi
    boolean existsByEmail(String email);
}
