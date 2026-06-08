package br.edu.fpo.Backend_SGC.controller;

import br.edu.fpo.Backend_SGC.dtos.movement.MovementDTO;
import br.edu.fpo.Backend_SGC.dtos.movement.PostMovementDTO;
import br.edu.fpo.Backend_SGC.services.MovementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movements")
@RequiredArgsConstructor
public class MovementController {

    private final MovementService service;

    @GetMapping
    public ResponseEntity<List<MovementDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/asset/{assetId}")
    public ResponseEntity<List<MovementDTO>> findByAsset(@PathVariable Long assetId) {
        return ResponseEntity.ok(service.findByAsset(assetId));
    }

    @PostMapping
    public ResponseEntity<MovementDTO> create(@Valid @RequestBody PostMovementDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }
}
