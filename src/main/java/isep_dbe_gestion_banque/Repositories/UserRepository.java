package isep_dbe_gestion_banque.Repositories;

import isep_dbe_gestion_banque.Entite.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
