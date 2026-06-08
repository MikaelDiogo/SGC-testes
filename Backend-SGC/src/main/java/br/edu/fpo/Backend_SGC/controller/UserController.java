package br.edu.fpo.Backend_SGC.controller;

import br.edu.fpo.Backend_SGC.dtos.GetUserDTO;
import br.edu.fpo.Backend_SGC.dtos.PatchUserDTO;
import br.edu.fpo.Backend_SGC.dtos.PostUserDTO;
import br.edu.fpo.Backend_SGC.dtos.PutUserDTO;
import br.edu.fpo.Backend_SGC.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<GetUserDTO>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetUserDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @PostMapping
    public ResponseEntity<GetUserDTO> create(@Valid @RequestBody PostUserDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GetUserDTO> update(@PathVariable Long id, @Valid @RequestBody PutUserDTO dto) {
        return ResponseEntity.ok(userService.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<GetUserDTO> patch(@PathVariable Long id, @RequestBody PatchUserDTO dto) {
        return ResponseEntity.ok(userService.patch(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
