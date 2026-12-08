package es.tartanga.prestamos;

// Un material del centro que se puede prestar (portátil, cámara, proyector...).
public class Material {
    private String codigo;
    private String nombre;
    private String prestadoA; // null si está disponible

    public Material() {
        // Constructor vacío necesario para que Jackson pueda leer el JSON
    }

    public Material(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public boolean estaDisponible() {
        return prestadoA == null;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPrestadoA() { return prestadoA; }
    public void setPrestadoA(String prestadoA) { this.prestadoA = prestadoA; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + (estaDisponible() ? " (disponible)" : " (prestado a " + prestadoA + ")");
    }
}
