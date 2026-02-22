package com.praneeth.repository;

import com.praneeth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);  // ✅ CHANGE BACK TO User (not Optional)
    User findByUsername(String username);

}
