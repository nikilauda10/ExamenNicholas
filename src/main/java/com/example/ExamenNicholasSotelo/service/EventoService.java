package com.example.ExamenNicholasSotelo.service;

import com.example.ExamenNicholasSotelo.model.Evento;
import com.example.ExamenNicholasSotelo.model.Organizador;
import com.example.ExamenNicholasSotelo.model.dto.EventoDTO;
import com.example.ExamenNicholasSotelo.repository.EventoRepository;
import com.example.ExamenNicholasSotelo.repository.OrganizadorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;

@Service
public class EventoService {
    private final EventoRepository eventRepo;
    private final OrganizadorRepository organizadorRepo;

    public EventoService(EventoRepository er, OrganizadorRepository or) {
        this.eventRepo = er;
        this.organizadorRepo = or;
    }

    @Transactional
    public EventoResponseDTO crear(Long organizadorId, EventoDTO dto) {
        Organizador org = organizadorRepo.findById(organizadorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organizador no encontrado"));

        Evento e = new Evento(dto.getTitulo(), dto.getDescripcion(), dto.getFecha(), dto.getCapacidad());
        e.setOrganizador(org);

        Evento eventoGuardado = eventRepo.save(e);
        return new EventoResponseDTO(
                eventoGuardado.getId(),
                eventoGuardado.getTitulo(),
                eventoGuardado.getDescipcion(),
                eventoGuardado.getFecha(),
                eventoGuardado.getCapacidad()
        );
    }

    @Transactional(readOnly = true)
    public List<EventoResponseDTO> listarPorOrganizador(Long id) {

        if (!organizadorRepo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Organizador no encontrado");
        }

        return eventRepo.findAll().stream()
                .filter(e -> e.getOrganizador() != null && e.getOrganizador().getId() == id)
                .map(e -> new EventoResponseDTO(e.getId(), e.getTitulo(), e.getDescipcion(), e.getFecha(), e.getCapacidad()))
                .toList();
    }

    public static class EventoResponseDTO {
        private Long id;
        private String titulo;
        private String descripcion;
        private String fecha;
        private Integer capacidad;

        public EventoResponseDTO(Long id, String titulo, String descripcion, String fecha, Integer capacidad) {
            this.id = id;
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.fecha = fecha;
            this.capacidad = capacidad;
        }

        public Long getId() { return id; }
        public String getTitulo() { return titulo; }
        public String getDescripcion() { return descripcion; }
        public String getFecha() { return fecha; }
        public Integer getCapacidad() { return capacidad; }
    }
}
