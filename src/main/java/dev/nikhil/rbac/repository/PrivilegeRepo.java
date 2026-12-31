package dev.nikhil.rbac.repository;

import dev.nikhil.rbac.model.Privilege;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface PrivilegeRepo extends JpaRepository<Privilege, Long> {
//    boolean ExistsByName(String privilege);

    Optional<Privilege> findByName(String privilege);
}
