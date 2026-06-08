package br.edu.fpo.Backend_SGC.dtos.enterprise;

import br.edu.fpo.Backend_SGC.entities.gestao.EnterpriseEntity;
import br.edu.fpo.Backend_SGC.entities.shared.EmailEntity;
import br.edu.fpo.Backend_SGC.entities.shared.LogoUrlEntity;
import br.edu.fpo.Backend_SGC.entities.shared.PhoneEntity;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class EnterpriseDTO {
    private Long id;
    private String name;
    private String cnpj;
    private String address;
    private List<ContactDTO> phones;
    private List<ContactDTO> emails;
    private List<String> logos;

    @Data
    @Builder
    public static class ContactDTO {
        private Long id;
        private String value;
        private String type;
    }

    public static EnterpriseDTO fromEntity(EnterpriseEntity entity) {
        return EnterpriseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .cnpj(entity.getCnpj())
                .address(entity.getAddress())
                .phones(entity.getPhones().stream()
                        .map(p -> ContactDTO.builder().id(p.getId()).value(p.getNumber()).type(p.getType()).build())
                        .toList())
                .emails(entity.getEmails().stream()
                        .map(e -> ContactDTO.builder().id(e.getId()).value(e.getAddress()).type(e.getType()).build())
                        .toList())
                .logos(entity.getLogos().stream().map(LogoUrlEntity::getUrl).toList())
                .build();
    }
}
