package br.edu.fpo.Backend_SGC.dtos.common;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NamedDTO {
    private Long id;
    private String name;
}
