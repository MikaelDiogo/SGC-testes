package br.edu.fpo.Backend_SGC.config;

import br.edu.fpo.Backend_SGC.entities.gestao.UserEntity;
import br.edu.fpo.Backend_SGC.enums.RoleUser;
import br.edu.fpo.Backend_SGC.repositories.gestao.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByEmail("admin@sgc.com").isEmpty()) {
            userRepository.save(UserEntity.builder()
                    .name("Administrador")
                    .email("admin@sgc.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(RoleUser.ADMIN)
                    .active(true)
                    .build());
        }
    }
}
