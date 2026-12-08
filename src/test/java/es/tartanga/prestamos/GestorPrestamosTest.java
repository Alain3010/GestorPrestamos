package es.tartanga.prestamos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GestorPrestamosTest {
    private GestorPrestamos gestor;

    @BeforeEach
    void preparar() {
        gestor = new GestorPrestamos(List.of(
                new Material("P01", "Portátil"),
                new Material("C01", "Cámara"),
                new Material("PR1", "Proyector")));
    }

    @Test
    void prestarMarcaElMaterialComoPrestado() {
        gestor.prestar("P01", "Ana");
        assertEquals(1, gestor.prestamosDe("Ana"));
        assertEquals(2, gestor.disponibles().size());
    }

    @Test
    void noSePuedePrestarDosVecesElMismoMaterial() {
        gestor.prestar("P01", "Ana");
        assertThrows(IllegalStateException.class, () -> gestor.prestar("P01", "Jon"));
    }

    @Test
    void unAlumnoNoPuedeSuperarElMaximo() {
        gestor.prestar("P01", "Ana");
        gestor.prestar("C01", "Ana");
        assertThrows(IllegalStateException.class, () -> gestor.prestar("PR1", "Ana"));
    }

    @Test
    void elAlumnoEsObligatorio() {
        assertThrows(IllegalArgumentException.class, () -> gestor.prestar("P01", " "));
    }

    @Test
    void devolverDejaElMaterialDisponible() {
        gestor.prestar("P01", "Ana");
        gestor.devolver("P01");
        assertEquals(3, gestor.disponibles().size());
    }

    @Test
    void noSePuedeDevolverAlgoNoPrestado() {
        assertThrows(IllegalStateException.class, () -> gestor.devolver("P01"));
    }
}
