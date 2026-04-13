package com.example.ms_matricula.service;

import com.example.ms_matricula.client.CursoClient;
import com.example.ms_matricula.dto.CursoDTO;
import com.example.ms_matricula.entity.Matricula;
import com.example.ms_matricula.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MatriculaService {
    private final MatriculaRepository matriculaRepository;
    private final CursoClient cursoClient;

    public List<Matricula> findAll() {
        return matriculaRepository.findAll();
    }

    public Matricula findById(Long id) {
        return matriculaRepository.findById(id);
    }

    public Matricula save(Matricula matricula) {
        return matriculaRepository.save(matricula);
    }

    public CursoDTO findCursoByMatriculaId(Long matriculaId) {
        Matricula matricula = matriculaRepository.findById(matriculaId);
        if (matricula == null) {
            return null;
        }
        log.info("Consultando curso con id {} desde ms-curso via Feign", matricula.getCursoId());
        return cursoClient.findById(matricula.getCursoId());
    }
}
