package com.example.ExamenNicholasSotelo.controller;


import com.example.ExamenNicholasSotelo.model.dto.EventoDTO;
import com.example.ExamenNicholasSotelo.service.EventoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/organizadores")
public class EventoController {
    private final EventoService service;

    public EventoController(EventoService s) {
        this.service = s;
    }

    @PostMapping("/{id}/eventos")
    public ResponseEntity<EventoService.EventoResponseDTO> crear(@PathVariable Long id, @Valid @RequestBody EventoDTO dto) {
        return new ResponseEntity<>(service.crear(id, dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}/eventos")
    public ResponseEntity<List<EventoService.EventoResponseDTO>> listarPorOrganizador(@PathVariable Long id) {
        return ResponseEntity.ok(service.listarPorOrganizador(id));
    }
}
