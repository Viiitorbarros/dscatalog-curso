package com.vitorbarros.dscatalog.repository;

import com.vitorbarros.dscatalog.models.Product;
import com.vitorbarros.dscatalog.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
}
