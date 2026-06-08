package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.serviceorder.PostServiceOrderDTO;
import br.edu.fpo.Backend_SGC.dtos.serviceorder.ServiceOrderDTO;
import br.edu.fpo.Backend_SGC.entities.historico.CalledEntity;
import br.edu.fpo.Backend_SGC.enums.StatusCalled;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.IUserRepository;
import br.edu.fpo.Backend_SGC.repositories.historico.ICalledRepository;
import br.edu.fpo.Backend_SGC.repositories.produtos.IAtivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceOrderService {

    private final ICalledRepository repository;
    private final IAtivoRepository assetRepository;
    private final IUserRepository userRepository;

    @Transactional(readOnly = true)
    public List<ServiceOrderDTO> findAll() {
        return repository.findAll().stream().map(ServiceOrderDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public ServiceOrderDTO findById(Long id) {
        return ServiceOrderDTO.fromEntity(getEntity(id));
    }

    @Transactional
    public ServiceOrderDTO create(PostServiceOrderDTO dto) {
        CalledEntity entity = CalledEntity.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(dto.getStatus() != null ? dto.getStatus() : StatusCalled.ABERTO)
                .maintenanceNotes(dto.getMaintenanceNotes())
                .createdAt(LocalDateTime.now())
                .build();
        applyRelations(entity, dto);
        return ServiceOrderDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public ServiceOrderDTO update(Long id, PostServiceOrderDTO dto) {
        CalledEntity entity = getEntity(id);
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
            if (dto.getStatus() == StatusCalled.CONCLUIDO || dto.getStatus() == StatusCalled.CANCELADO) {
                entity.setClosedAt(LocalDateTime.now());
            }
        }
        entity.setMaintenanceNotes(dto.getMaintenanceNotes());
        applyRelations(entity, dto);
        return ServiceOrderDTO.fromEntity(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Ordem de servico nao encontrada: " + id);
        }
        repository.deleteById(id);
    }

    private CalledEntity getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ordem de servico nao encontrada: " + id));
    }

    private void applyRelations(CalledEntity entity, PostServiceOrderDTO dto) {
        if (dto.getAssetId() != null) {
            entity.setAsset(assetRepository.findById(dto.getAssetId())
                    .orElseThrow(() -> new ResourceNotFoundException("Ativo nao encontrado: " + dto.getAssetId())));
        }
        if (dto.getReporterId() != null) {
            entity.setReporter(userRepository.findById(dto.getReporterId())
                    .orElseThrow(() -> new ResourceNotFoundException("Solicitante nao encontrado: " + dto.getReporterId())));
        }
        if (dto.getAssigneeId() != null) {
            entity.setAssignee(userRepository.findById(dto.getAssigneeId())
                    .orElseThrow(() -> new ResourceNotFoundException("Responsavel nao encontrado: " + dto.getAssigneeId())));
        }
    }
}
