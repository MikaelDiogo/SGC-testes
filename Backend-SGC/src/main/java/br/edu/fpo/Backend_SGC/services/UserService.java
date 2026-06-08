package br.edu.fpo.Backend_SGC.services;

import br.edu.fpo.Backend_SGC.dtos.GetUserDTO;
import br.edu.fpo.Backend_SGC.dtos.PatchUserDTO;
import br.edu.fpo.Backend_SGC.dtos.PostUserDTO;
import br.edu.fpo.Backend_SGC.dtos.PutUserDTO;
import br.edu.fpo.Backend_SGC.entities.gestao.UserEntity;
import br.edu.fpo.Backend_SGC.exceptions.BusinessException;
import br.edu.fpo.Backend_SGC.exceptions.ResourceNotFoundException;
import br.edu.fpo.Backend_SGC.repositories.gestao.ISectorRepository;
import br.edu.fpo.Backend_SGC.repositories.gestao.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final IUserRepository userRepository;
    private final ISectorRepository sectorRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<GetUserDTO> findAll() {
        return userRepository.findAll().stream().map(GetUserDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public GetUserDTO findById(Long id) {
        return GetUserDTO.fromEntity(getEntity(id));
    }

    @Transactional(readOnly = true)
    public UserEntity getEntity(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario nao encontrado: " + id));
    }

    @Transactional
    public GetUserDTO create(PostUserDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Email ja cadastrado");
        }
        UserEntity entity = UserEntity.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(dto.getRole())
                .phone(dto.getPhone())
                .active(dto.isActive())
                .build();
        applySector(entity, dto.getSectorId());
        return GetUserDTO.fromEntity(userRepository.save(entity));
    }

    @Transactional
    public GetUserDTO update(Long id, PutUserDTO dto) {
        UserEntity entity = getEntity(id);
        if (!entity.getEmail().equals(dto.getEmail()) && userRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Email ja cadastrado");
        }
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setRole(dto.getRole());
        entity.setPhone(dto.getPhone());
        entity.setActive(dto.isActive());
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            entity.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        applySector(entity, dto.getSectorId());
        return GetUserDTO.fromEntity(userRepository.save(entity));
    }

    @Transactional
    public GetUserDTO patch(Long id, PatchUserDTO dto) {
        UserEntity entity = getEntity(id);
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getEmail() != null) {
            if (!entity.getEmail().equals(dto.getEmail()) && userRepository.existsByEmail(dto.getEmail())) {
                throw new BusinessException("Email ja cadastrado");
            }
            entity.setEmail(dto.getEmail());
        }
        if (dto.getRole() != null) entity.setRole(dto.getRole());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getActive() != null) entity.setActive(dto.getActive());
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            entity.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        if (dto.getSectorId() != null) applySector(entity, dto.getSectorId());
        return GetUserDTO.fromEntity(userRepository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario nao encontrado: " + id);
        }
        userRepository.deleteById(id);
    }

    private void applySector(UserEntity entity, Long sectorId) {
        if (sectorId == null) {
            entity.setSector(null);
            return;
        }
        entity.setSector(sectorRepository.findById(sectorId)
                .orElseThrow(() -> new ResourceNotFoundException("Setor nao encontrado: " + sectorId)));
    }
}
