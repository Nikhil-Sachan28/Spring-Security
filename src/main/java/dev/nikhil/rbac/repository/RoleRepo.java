package dev.nikhil.rbac.repository;

import dev.nikhil.rbac.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface RoleRepo extends JpaRepository<Role, Long> {

    Boolean existsByName(String role);

    Role findByName(String string);

    List<Role> findByNameIn(Set<String> roleNames);
}
