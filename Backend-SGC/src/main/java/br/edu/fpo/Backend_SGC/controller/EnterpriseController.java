package br.edu.fpo.Backend_SGC.controller;

import br.edu.fpo.Backend_SGC.dtos.enterprise.EnterpriseDTO;
import br.edu.fpo.Backend_SGC.dtos.enterprise.PostEnterpriseDTO;
import br.edu.fpo.Backend_SGC.services.EnterpriseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enterprises")
@RequiredArgsConstructor
public class EnterpriseController {

    private final EnterpriseService service;

    @GetMapping
    public ResponseEntity<List<EnterpriseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnterpriseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<EnterpriseDTO> create(@Valid @RequestBody PostEnterpriseDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnterpriseDTO> update(@PathVariable Long id, @Valid @RequestBody PostEnterpriseDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
