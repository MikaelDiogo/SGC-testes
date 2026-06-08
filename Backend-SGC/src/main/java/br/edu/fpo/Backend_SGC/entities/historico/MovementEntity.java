package br.edu.fpo.Backend_SGC.entities.historico;

import br.edu.fpo.Backend_SGC.entities.gestao.SectorEntity;
import br.edu.fpo.Backend_SGC.entities.gestao.UserEntity;
import br.edu.fpo.Backend_SGC.entities.produtos.AtivoEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "movements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovementEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_id", nullable = false)
    private AtivoEntity asset;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_sector_id")
    private SectorEntity fromSector;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_sector_id", nullable = false)
    private SectorEntity toSector;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "moved_by_id")
    private UserEntity movedBy;

    @Column(nullable = false)
    @Builder.Default
    private LocalDateTime movementDate = LocalDateTime.now();

    @Column(length = 500)
    private String reason;
}
