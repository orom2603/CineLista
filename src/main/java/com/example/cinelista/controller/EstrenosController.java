package com.example.cinelista.controller;

import com.example.cinelista.model.Estreno;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;

@Controller
public class EstrenosController {

    private static final List<Estreno> ESTRENOS = List.of(
            new Estreno(1L, "Dune: Parte 2", "2024-03-01", "Ciencia Ficción", "Max"),
            new Estreno(2L, "Stranger Things (T5)", "2025-11-06", "Drama / Fantasía", "Netflix"),
            new Estreno(3L, "The Mandalorian & Grogu", "2026-05-22", "Acción / Aventura", "Disney+"),
            new Estreno(4L, "The Boys (T5)", "2026-04-10", "Superhéroes", "Prime Video"),
            new Estreno(5L, "Severance (T2)", "2025-01-17", "Thriller Psicológico", "Apple TV+")
    );

    @GetMapping("/estrenos")
    public String estrenos() {
        return "estrenos";
    }

    @GetMapping("/api/estrenos")
    @Operation(tags = "Estrenos", summary = "Consultar estrenos",
            description = "Devuelve el título, la fecha, el género y la plataforma de cada estreno de ejemplo.")
    @ResponseBody
    public List<Estreno> apiEstrenos() {
        return ESTRENOS;
    }
}
