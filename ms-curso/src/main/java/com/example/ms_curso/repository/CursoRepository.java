package com.example.ms_curso.repository;

import com.example.ms_curso.entity.Curso;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CursoRepository {
    private final List<Curso> cursos;
    private final AtomicLong idCounter = new AtomicLong(0);

    public CursoRepository() {
        cursos = new ArrayList<>();
        save(Curso.builder().nombre("Desarrollo de Aplicaciones Distribuidas").descripcion("Microservicios con Spring Cloud").estado(true).build());
        save(Curso.builder().nombre("Base de Datos Avanzada").descripcion("SQL y NoSQL en entornos empresariales").estado(true).build());
        save(Curso.builder().nombre("Arquitectura de Software").descripcion("Patrones y principios de diseño").estado(true).build());
        save(Curso.builder().nombre("Seguridad Informática").descripcion("Ciberseguridad y ethical hacking").estado(false).build());
    }

    public List<Curso> findAll() {
        return cursos;
    }

    public Curso findById(Long id) {
        return cursos.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public Curso save(Curso curso) {
        if (curso.getId() == null) {
            curso.setId(idCounter.incrementAndGet());
        }
        cursos.add(curso);
        return curso;
    }
}
