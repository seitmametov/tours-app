package com.devbaktiyarov.tours_app.repository;

import com.devbaktiyarov.tours_app.entity.Role;

import java.util.Optional;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long>{
    Optional<Role> findByName(String name);
    Set<Role> findByNameIn(Set<String> names);
}
