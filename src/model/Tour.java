package model;

public class Tour {
    private String nombre;
    private String tipo;
    private int precio;
    private Guia guiaAsignado;

    public Tour(String nombre, String tipo, int precio, Guia guiaAsignado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.guiaAsignado = guiaAsignado;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getPrecio() { return precio; }
    public void setPrecio(int precio) { this.precio = precio; }

    public Guia getGuiaAsignado() { return guiaAsignado; }
    public void setGuiaAsignado(Guia guiaAsignado) { this.guiaAsignado = guiaAsignado; }

    @Override
    public String toString() {
        return "Tour [Nombre=" + nombre + ", Tipo=" + tipo + ", Precio=$" + precio + " | " + guiaAsignado + "]";
    }
}