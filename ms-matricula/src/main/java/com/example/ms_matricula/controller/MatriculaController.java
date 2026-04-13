package com.example.ms_matricula.controller;

import com.example.ms_matricula.dto.CursoDTO;
import com.example.ms_matricula.entity.Matricula;
import com.example.ms_matricula.service.MatriculaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/matriculas")
public class MatriculaController {
    private final MatriculaService matriculaService;

    @GetMapping
    public ResponseEntity<List<Matricula>> findAll() {
        log.info("Listando todas las matrículas");
        return ResponseEntity.ok(matriculaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Matricula> findById(@PathVariable Long id) {
        log.info("Buscando matrícula con id: {}", id);
        Matricula matricula = matriculaService.findById(id);
        if (matricula == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(matricula);
    }

    @PostMapping
    public ResponseEntity<Matricula> save(@RequestBody Matricula matricula) {
        log.info("Creando matrícula para alumno: {}", matricula.getAlumno());
        return ResponseEntity.ok(matriculaService.save(matricula));
    }

    @GetMapping("/{id}/curso")
    public ResponseEntity<CursoDTO> findCursoByMatriculaId(@PathVariable Long id) {
        log.info("Buscando curso de la matrícula con id: {}", id);
        CursoDTO curso = matriculaService.findCursoByMatriculaId(id);
        if (curso == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(curso);
    }
}
