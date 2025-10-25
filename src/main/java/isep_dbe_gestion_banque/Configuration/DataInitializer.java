package isep_dbe_gestion_banque.Configuration;

import isep_dbe_gestion_banque.Entite.Role;
import isep_dbe_gestion_banque.Entite.User;
import isep_dbe_gestion_banque.Repositories.RoleRepository;
import isep_dbe_gestion_banque.Repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Créer les rôles s'ils n'existent pas
        Role userRole = roleRepository.findByName("USER")
                .orElseGet(() -> {
                    Role role = new Role("USER");
                    return roleRepository.save(role);
                });

        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> {
                    Role role = new Role("ADMIN");
                    return roleRepository.save(role);
                });

        // Créer l'utilisateur fatou
        if (userRepository.findByUsername("fatou").isEmpty()) {
            User user = new User();
            user.setUsername("fatou");
            user.setPassword(passwordEncoder.encode("admin"));
            user.setRoles(Set.of(userRole));
            userRepository.save(user);
            System.out.println("=== UTILISATEUR CRÉÉ ===");
            System.out.println("Username: fatou");
            System.out.println("Password: admin");
            System.out.println("========================");
        }

        // Créer un utilisateur admin
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRoles(Set.of(adminRole));
            userRepository.save(admin);
            System.out.println("=== ADMIN CRÉÉ ===");
            System.out.println("Username: admin");
            System.out.println("Password: admin123");
            System.out.println("===================");
        }
    }
}
