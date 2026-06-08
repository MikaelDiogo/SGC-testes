package br.edu.fpo.Backend_SGC.dtos.asset;

import br.edu.fpo.Backend_SGC.enums.AssetStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PostAssetDTO {
    @NotBlank
    private String patrimonyTag;
    private Long productId;
    private Long sectorId;
    private Long buildingId;
    private AssetStatus status = AssetStatus.ATIVO;
    private LocalDate acquisitionDate;
    private BigDecimal acquisitionValue;
    private Long responsibleId;
    private String notes;
}
