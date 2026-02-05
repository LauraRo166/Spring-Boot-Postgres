package ieti.postgres.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ieti.postgres.data.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}

