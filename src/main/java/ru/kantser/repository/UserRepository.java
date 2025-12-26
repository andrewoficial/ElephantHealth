package ru.kantser.repository;  // Исправьте на ru.kantser.repository, если нужно

import ru.kantser.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}