package com.example.cinelista;

import com.example.cinelista.exceptions.estadoException;
import com.example.cinelista.exceptions.valoracionException;
import com.example.cinelista.model.Pelicula;
import com.example.cinelista.repository.PeliculaRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PeliculaRepositoryTest {
    @Test
    void guardarBuscarYEliminar() {
        var repo = new PeliculaRepository();
        var p = repo.save(new Pelicula(null, "Demo", "Drama", "Max", "visto", 10));
        assertNotNull(p.getId());
        assertSame(p, repo.findById(p.getId()).orElseThrow());
        assertTrue(repo.deleteById(p.getId()));
        assertTrue(repo.findById(p.getId()).isEmpty());
        assertFalse(repo.deleteById(p.getId()));
    }

    @Test
    void validarEstadoYValoracion() {
        var p = new Pelicula(null, "Demo", "Drama", "Max", "pendiente", 1);
        assertEquals("pendiente", p.getEstado());
        assertThrows(estadoException.class, () -> p.setEstado(null));
        assertThrows(estadoException.class, () -> p.setEstado("otro"));
        assertThrows(valoracionException.class, () -> p.setValoracion(null));
        assertThrows(valoracionException.class, () -> p.setValoracion(0));
        assertThrows(valoracionException.class, () ->
            new Pelicula(null, "Demo", "Drama", "Max", "visto", 11));
    }
}
