package es.tartanga.prestamos;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class Principal {
    public static void main(String[] args) throws IOException {
        AlmacenJson almacen = new AlmacenJson(new File("materiales.json"));
        List<Material> guardados = almacen.cargar();

        GestorPrestamos gestor = new GestorPrestamos(guardados);
        if (guardados.isEmpty()) {
            gestor.anadir(new Material("P01", "Portátil Dell"));
            gestor.anadir(new Material("C01", "Cámara Canon"));
            gestor.anadir(new Material("PR1", "Proyector Epson"));
        }

        try {
            gestor.prestar("P01", "Ana");
            gestor.prestar("C01", "Ana");
            gestor.prestar("PR1", "Ana"); // falla: máximo 2 préstamos
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Materiales:");
        gestor.getMateriales().forEach(System.out::println);

        almacen.guardar(gestor.getMateriales());
        System.out.println("Guardado en materiales.json");
    }
}
