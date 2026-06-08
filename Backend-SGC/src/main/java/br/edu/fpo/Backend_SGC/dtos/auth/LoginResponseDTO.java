package br.edu.fpo.Backend_SGC.dtos.auth;

import br.edu.fpo.Backend_SGC.dtos.GetUserDTO;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDTO {
    private String token;
    private GetUserDTO user;
}
