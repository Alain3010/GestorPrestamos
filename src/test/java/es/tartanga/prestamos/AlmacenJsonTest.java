package es.tartanga.prestamos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlmacenJsonTest {

    @Test
    void guardaYCargaLosMaterialesEnJson(@TempDir File carpeta) throws Exception {
        AlmacenJson almacen = new AlmacenJson(new File(carpeta, "materiales.json"));
        Material portatil = new Material("P01", "Portátil");
        portatil.setPrestadoA("Ana");

        almacen.guardar(List.of(portatil, new Material("C01", "Cámara")));
        List<Material> leidos = almacen.cargar();

        assertEquals(2, leidos.size());
        assertEquals("Ana", leidos.get(0).getPrestadoA());
        assertTrue(leidos.get(1).estaDisponible());
    }
}
