package com.vitorbarros.dscatalog.repository;

import com.vitorbarros.dscatalog.models.Product;
import com.vitorbarros.dscatalog.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
