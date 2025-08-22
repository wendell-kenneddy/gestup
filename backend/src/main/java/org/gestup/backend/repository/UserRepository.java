package org.gestup.backend.repository;

import org.gestup.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<org.gestup.backend.model.User, String> {
    Optional<User> findByEmail(@Param("email") String email);
}
