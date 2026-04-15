package com.example.ExamenNicholasSotelo.controller;



import com.example.ExamenNicholasSotelo.model.Organizador;
import com.example.ExamenNicholasSotelo.model.dto.EventoDTO;
import com.example.ExamenNicholasSotelo.model.dto.OrganizadorDTO;
import com.example.ExamenNicholasSotelo.service.OrganizadorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/organizadores")
public class OrganizadorController {
    private final OrganizadorService service;


    public OrganizadorController(OrganizadorService s) {
        this.service = s;
    }


    @PostMapping
    public ResponseEntity<OrganizadorService.OrganizadorResponseDTO> crear(@Valid @RequestBody OrganizadorDTO dto) {
        return new ResponseEntity<>(service.crear(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<OrganizadorService.OrganizadorResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarOrganizadorPorId(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<OrganizadorService.OrganizadorResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody OrganizadorDTO dto) {
        return ResponseEntity.ok(service.actualizar(id, dto));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
