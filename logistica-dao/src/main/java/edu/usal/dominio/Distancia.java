package edu.usal.dominio;

public class Distancia {

    private int id;
    private Destino origen;
    private Destino destino;
    private int kilometros;

    public Distancia() {
    }

    public Distancia(int id, Destino origen, Destino destino, int kilometros) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.kilometros = kilometros;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Destino getOrigen() {
        return origen;
    }

    public void setOrigen(Destino origen) {
        this.origen = origen;
    }

    public Destino getDestino() {
        return destino;
    }

    public void setDestino(Destino destino) {
        this.destino = destino;
    }

    public int getKilometros() {
        return kilometros;
    }

    public void setKilometros(int kilometros) {
        this.kilometros = kilometros;
    }
}
