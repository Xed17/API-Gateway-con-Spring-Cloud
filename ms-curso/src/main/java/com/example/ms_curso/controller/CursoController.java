package com.example.ms_curso.controller;

import com.example.ms_curso.entity.Curso;
import com.example.ms_curso.service.CursoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cursos")
public class CursoController {
    private final CursoService cursoService;

    @GetMapping
    public ResponseEntity<List<Curso>> findAll() {
        log.info("Listando todos los cursos");
        return ResponseEntity.ok(cursoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> findById(@PathVariable Long id) {
        log.info("Buscando curso con id: {}", id);
        Curso curso = cursoService.findById(id);
        if (curso == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(curso);
    }

    @PostMapping
    public ResponseEntity<Curso> save(@RequestBody Curso curso) {
        log.info("Creando curso: {}", curso.getNombre());
        return ResponseEntity.ok(cursoService.save(curso));
    }
}
