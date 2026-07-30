package edu.usal.dominio;

public class CategoriaChofer {

    private int id;
    private String nombre;
    private double toneladasMaximas;

    public CategoriaChofer() {
    }

    public CategoriaChofer(int id, String nombre, double toneladasMaximas) {
        this.id = id;
        this.nombre = nombre;
        this.toneladasMaximas = toneladasMaximas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getToneladasMaximas() {
        return toneladasMaximas;
    }

    public void setToneladasMaximas(double toneladasMaximas) {
        this.toneladasMaximas = toneladasMaximas;
    }
}
