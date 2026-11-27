package com.rental.vehiclerental.repository;
import com.rental.vehiclerental.entity.User; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional; import java.util.List;
public interface UserRepository extends JpaRepository<User,Long>{ Optional<User> findByEmailIgnoreCase(String email); boolean existsByEmailIgnoreCase(String email); List<User> findByRole(String role); }
