package edu.usal.dominio;

public class Destino {

    private int id;
    private String nombre;

    public Destino() {
    }

    public Destino(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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
}
