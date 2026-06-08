package br.edu.fpo.Backend_SGC.entities.produtos;

import br.edu.fpo.Backend_SGC.entities.gestao.BuildingEntity;
import br.edu.fpo.Backend_SGC.entities.gestao.SectorEntity;
import br.edu.fpo.Backend_SGC.entities.gestao.UserEntity;
import br.edu.fpo.Backend_SGC.enums.AssetStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "ativos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AtivoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String patrimonyTag;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private ProductEntity product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sector_id")
    private SectorEntity sector;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id")
    private BuildingEntity building;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private AssetStatus status = AssetStatus.ATIVO;

    private LocalDate acquisitionDate;

    @Column(precision = 15, scale = 2)
    private BigDecimal acquisitionValue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsible_id")
    private UserEntity responsible;

    @Column(length = 1000)
    private String notes;
}
