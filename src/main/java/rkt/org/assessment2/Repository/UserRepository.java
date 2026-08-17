package rkt.org.assessment2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.assessment2.Entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByName(String name);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByName(String name);
}
