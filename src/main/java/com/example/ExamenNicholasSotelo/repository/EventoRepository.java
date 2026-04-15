package com.example.ExamenNicholasSotelo.repository;


import com.example.ExamenNicholasSotelo.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {}
