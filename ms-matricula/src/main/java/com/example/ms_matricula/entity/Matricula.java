package com.example.ms_matricula.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Matricula {
    private Long id;
    private String alumno;
    private Long cursoId;
    private LocalDate fecha;
    private boolean estado;
}
