package com.example.ms_matricula.client;

import com.example.ms_matricula.dto.CursoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-curso")
public interface CursoClient {

    @GetMapping("/api/v1/cursos/{id}")
    CursoDTO findById(@PathVariable("id") Long id);
}
