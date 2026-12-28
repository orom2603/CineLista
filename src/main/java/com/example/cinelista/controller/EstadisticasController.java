package com.example.cinelista.controller;

import com.example.cinelista.model.Estadistica;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;

@Controller
public class EstadisticasController {

    private static final List<Estadistica> ESTADISTICAS = List.of(
            new Estadistica(1L, "Nebula Roja", "Drama", 200000L, 7),
            new Estadistica(2L, "El Ultimo Faro", "Suspense", 400L, 9),
            new Estadistica(3L, "Codigo Fantasma", "Terror", 25410L, 2),
            new Estadistica(4L, "Risas de Medianoche", "Comedia", 54205470L, 10),
            new Estadistica(5L, "Fuego Cruzado", "Acción", 457800L, 8)
    );

    @GetMapping("/estadisticas")
    public String estadisticas() {
        return "estadisticas";
    }

    @GetMapping("/api/estadisticas")
    @Operation(tags = "Estadísticas", summary = "Consultar taquilla y notas",
            description = "Devuelve los datos de ejemplo del informe. Los filtros y el total se calculan en el navegador.")
    @ResponseBody
    public List<Estadistica> apiEstadisticas() {
        return ESTADISTICAS;
    }
}
