package br.edu.fpo.Backend_SGC.dtos;

import br.edu.fpo.Backend_SGC.enums.RoleUser;
import lombok.Data;

@Data
public class PatchUserDTO {
    private String name;
    private String email;
    private String password;
    private RoleUser role;
    private Long sectorId;
    private String phone;
    private Boolean active;
}
