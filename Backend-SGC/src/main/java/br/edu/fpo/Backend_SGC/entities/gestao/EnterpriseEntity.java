package br.edu.fpo.Backend_SGC.entities.gestao;

import br.edu.fpo.Backend_SGC.entities.shared.EmailEntity;
import br.edu.fpo.Backend_SGC.entities.shared.LogoUrlEntity;
import br.edu.fpo.Backend_SGC.entities.shared.PhoneEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "enterprises")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnterpriseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 18, unique = true)
    private String cnpj;

    @Column(length = 300)
    private String address;

    @OneToMany(mappedBy = "enterprise", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<PhoneEntity> phones = new ArrayList<>();

    @OneToMany(mappedBy = "enterprise", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<EmailEntity> emails = new ArrayList<>();

    @OneToMany(mappedBy = "enterprise", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<LogoUrlEntity> logos = new ArrayList<>();
}
