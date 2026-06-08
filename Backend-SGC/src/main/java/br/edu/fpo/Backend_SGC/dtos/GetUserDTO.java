package br.edu.fpo.Backend_SGC.dtos;

import br.edu.fpo.Backend_SGC.entities.gestao.UserEntity;
import br.edu.fpo.Backend_SGC.enums.RoleUser;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetUserDTO {
    private Long id;
    private String name;
    private String email;
    private RoleUser role;
    private Long sectorId;
    private String sectorName;
    private String phone;
    private boolean active;

    public static GetUserDTO fromEntity(UserEntity entity) {
        return GetUserDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .role(entity.getRole())
                .sectorId(entity.getSector() != null ? entity.getSector().getId() : null)
                .sectorName(entity.getSector() != null ? entity.getSector().getName() : null)
                .phone(entity.getPhone())
                .active(entity.isActive())
                .build();
    }
}
