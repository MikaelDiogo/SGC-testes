package br.edu.fpo.Backend_SGC.dtos;

import br.edu.fpo.Backend_SGC.enums.RoleUser;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PutUserDTO {
    @NotBlank
    private String name;
    @NotBlank @Email
    private String email;
    private String password;
    @NotNull
    private RoleUser role;
    private Long sectorId;
    private String phone;
    private boolean active;
}
