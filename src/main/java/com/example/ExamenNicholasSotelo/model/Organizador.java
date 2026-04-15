package com.example.ExamenNicholasSotelo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="organizadores")
public class Organizador {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nombre;
    private String email;
    private String telefono;
    @OneToMany(mappedBy = "organizador",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Evento> eventos= new ArrayList<>();

    public Organizador(){
    }
    public Organizador(String nombre,String email, String telefono){
        this.nombre=nombre;
        this.email=email;
        this.telefono=telefono;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Evento> getEventos() {
        return eventos;
    }

    public void setEventos(List<Evento> eventos) {
        this.eventos = eventos;
    }
}