package es.tartanga.prestamos;

import java.util.ArrayList;
import java.util.List;

// Reglas de negocio de los préstamos.
public class GestorPrestamos {
    public static final int MAX_PRESTAMOS_POR_ALUMNO = 2;

    private final List<Material> materiales;

    public GestorPrestamos(List<Material> materiales) {
        this.materiales = new ArrayList<>(materiales);
    }

    public void anadir(Material material) {
        if (buscar(material.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un material con código " + material.getCodigo());
        }
        materiales.add(material);
    }

    public void prestar(String codigo, String alumno) {
        if (alumno == null || alumno.isBlank()) {
            throw new IllegalArgumentException("El nombre del alumno es obligatorio");
        }
        Material material = buscarObligatorio(codigo);
        if (!material.estaDisponible()) {
            throw new IllegalStateException(material.getNombre() + " ya está prestado");
        }
        if (prestamosDe(alumno) >= MAX_PRESTAMOS_POR_ALUMNO) {
            throw new IllegalStateException(alumno + " ya tiene " + MAX_PRESTAMOS_POR_ALUMNO + " préstamos");
        }
        material.setPrestadoA(alumno);
    }

    public void devolver(String codigo) {
        Material material = buscarObligatorio(codigo);
        if (material.estaDisponible()) {
            throw new IllegalStateException(material.getNombre() + " no estaba prestado");
        }
        material.setPrestadoA(null);
    }

    public long prestamosDe(String alumno) {
        return materiales.stream().filter(m -> alumno.equals(m.getPrestadoA())).count();
    }

    public List<Material> disponibles() {
        return materiales.stream().filter(Material::estaDisponible).toList();
    }

    public List<Material> getMateriales() {
        return materiales;
    }

    private Material buscar(String codigo) {
        return materiales.stream().filter(m -> m.getCodigo().equals(codigo)).findFirst().orElse(null);
    }

    private Material buscarObligatorio(String codigo) {
        Material material = buscar(codigo);
        if (material == null) {
            throw new IllegalArgumentException("No existe el material " + codigo);
        }
        return material;
    }
}
