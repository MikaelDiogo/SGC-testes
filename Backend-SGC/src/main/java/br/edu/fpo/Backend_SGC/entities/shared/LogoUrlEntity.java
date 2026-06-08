package br.edu.fpo.Backend_SGC.entities.shared;

import br.edu.fpo.Backend_SGC.entities.gestao.EnterpriseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "logo_urls")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LogoUrlEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String url;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enterprise_id")
    @JsonIgnore
    private EnterpriseEntity enterprise;
}
