package br.com.traumfabrik.starwars.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.traumfabrik.starwars.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

}
