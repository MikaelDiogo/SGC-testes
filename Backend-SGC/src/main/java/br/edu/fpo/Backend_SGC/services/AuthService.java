package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.GetUserDTO;
import br.edu.fpo.Backend_SGC.dtos.auth.LoginRequestDTO;
import br.edu.fpo.Backend_SGC.dtos.auth.LoginResponseDTO;
import br.edu.fpo.Backend_SGC.exceptions.BusinessException;
import br.edu.fpo.Backend_SGC.repositories.gestao.IUserRepository;
import br.edu.fpo.Backend_SGC.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final IUserRepository userRepository;

    public LoginResponseDTO login(LoginRequestDTO request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (Exception ex) {
            throw new BusinessException("Credenciais invalidas");
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtService.generateToken(userDetails);
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessException("Usuario nao encontrado"));

        return LoginResponseDTO.builder()
                .token(token)
                .user(GetUserDTO.fromEntity(user))
                .build();
    }
}
