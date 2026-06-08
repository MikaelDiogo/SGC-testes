package br.edu.fpo.Backend_SGC.dtos.enterprise;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class PostEnterpriseDTO {
    @NotBlank
    private String name;
    private String cnpj;
    private String address;
    private List<EnterpriseDTO.ContactDTO> phones;
    private List<EnterpriseDTO.ContactDTO> emails;
    private List<String> logos;
}
