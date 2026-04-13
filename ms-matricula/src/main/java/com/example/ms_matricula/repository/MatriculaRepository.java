package com.example.ms_matricula.repository;

import com.example.ms_matricula.entity.Matricula;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class MatriculaRepository {
    private final List<Matricula> matriculas;
    private final AtomicLong idCounter = new AtomicLong(0);

    public MatriculaRepository() {
        matriculas = new ArrayList<>();
        save(Matricula.builder().alumno("Juan Pérez").cursoId(1L).fecha(LocalDate.of(2026, 3, 15)).estado(true).build());
        save(Matricula.builder().alumno("María García").cursoId(2L).fecha(LocalDate.of(2026, 3, 16)).estado(true).build());
        save(Matricula.builder().alumno("Carlos López").cursoId(1L).fecha(LocalDate.of(2026, 3, 17)).estado(true).build());
        save(Matricula.builder().alumno("Ana Torres").cursoId(3L).fecha(LocalDate.of(2026, 3, 18)).estado(false).build());
        save(Matricula.builder().alumno("Pedro Ramírez").cursoId(2L).fecha(LocalDate.of(2026, 3, 20)).estado(true).build());
    }

    public List<Matricula> findAll() {
        return matriculas;
    }

    public Matricula findById(Long id) {
        return matriculas.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    public Matricula save(Matricula matricula) {
        if (matricula.getId() == null) {
            matricula.setId(idCounter.incrementAndGet());
        }
        matriculas.add(matricula);
        return matricula;
    }
}
