package com.example.ExamenNicholasSotelo.service;



import com.example.ExamenNicholasSotelo.model.Organizador;
import com.example.ExamenNicholasSotelo.model.dto.OrganizadorDTO;
import com.example.ExamenNicholasSotelo.repository.OrganizadorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrganizadorService {
    private final OrganizadorRepository repo;

    public OrganizadorService(OrganizadorRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public OrganizadorResponseDTO crear(OrganizadorDTO dto) {
        Organizador o = repo.save(new Organizador(dto.getNombre(), dto.getEmail(), dto.getTelefono()));
        return new OrganizadorResponseDTO(o.getId(), o.getNombre(), o.getEmail(), o.getTelefono());
    }

    @Transactional(readOnly = true)
    public List<OrganizadorResponseDTO> listar() {
        return repo.findAll().stream()
                .map(o -> new OrganizadorResponseDTO(o.getId(), o.getNombre(), o.getEmail(), o.getTelefono()))
                .toList();
    }

    @Transactional(readOnly = true)
    public Map<String, Object> buscarOrganizadorPorId(Long id) {

        Organizador organizador = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organizador no encontrado"));


        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id", organizador.getId());
        response.put("nombre", organizador.getNombre());
        response.put("email", organizador.getEmail());
        response.put("telefono", organizador.getTelefono());
        return response;
    }


    @Transactional
    public OrganizadorResponseDTO actualizar(Long id, OrganizadorDTO dto) {
        Organizador organizador = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organizador no encontrado"));

        organizador.setNombre(dto.getNombre());
        organizador.setEmail(dto.getEmail());
        organizador.setTelefono(dto.getTelefono());

        Organizador o = repo.save(organizador);
        return new OrganizadorResponseDTO(o.getId(), o.getNombre(), o.getEmail(), o.getTelefono());
    }


    @Transactional
    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Organizador no encontrado");
        }
        repo.deleteById(id);
    }

    public static class OrganizadorResponseDTO {
        private Long id;
        private String nombre;
        private String email;
        private String telefono;

        public OrganizadorResponseDTO(Long id, String nombre, String email, String telefono) {
            this.id = id;
            this.nombre = nombre;
            this.email = email;
            this.telefono = telefono;
        }

        public Long getId() { return id; }
        public String getNombre() { return nombre; }
        public String getEmail() { return email; }
        public String getTelefono() { return telefono; }
    }
}