package ru.gb.springdemo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.gb.springdemo.model.Role;
import ru.gb.springdemo.model.User;
import ru.gb.springdemo.repository.RoleRepository;
import ru.gb.springdemo.repository.UserRepository;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.count() == 0) {
            Role adminRole = new Role();
            adminRole.setName("ADMIN");
            roleRepository.save(adminRole);

            Role readerRole = new Role();
            readerRole.setName("READER");
            roleRepository.save(readerRole);

            Role userRole = new Role();
            userRole.setName("USER");
            roleRepository.save(userRole);
        }

        if (userRepository.count() == 0) {
            Role adminRole = roleRepository.findByName("ADMIN").get();
            Role readerRole = roleRepository.findByName("READER").get();
            Role userRole = roleRepository.findByName("USER").get();

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setRoles(Set.of(adminRole, readerRole, userRole));
            userRepository.save(admin);

            User reader = new User();
            reader.setUsername("reader");
            reader.setPassword(passwordEncoder.encode("reader"));
            reader.setRoles(Set.of(readerRole, userRole));
            userRepository.save(reader);

            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user"));
            user.setRoles(Set.of(userRole));
            userRepository.save(user);
        }
    }
}