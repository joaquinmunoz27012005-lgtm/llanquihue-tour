package model;

public class Guia {
    private String nombreGuia;
    private String telefono;

    public Guia(String nombreGuia, String telefono) {
        this.nombreGuia = nombreGuia;
        this.telefono = telefono;
    }

    public String getNombreGuia() {
        return nombreGuia;
    }

    public void setNombreGuia(String nombreGuia) {
        this.nombreGuia = nombreGuia;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Guía: " + nombreGuia + " (Tel: " + telefono + ")";
    }
}