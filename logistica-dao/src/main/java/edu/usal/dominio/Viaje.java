package edu.usal.dominio;

public class Viaje {

    private int id;
    private Chofer chofer;
    private Camion camion;
    private Destino origen;
    private Destino destino;
    private int distancia;
    private double tiempoEstimadoDias;
    private int tanquesALlenar;
    private String estado;

    public Viaje() {
    }

    public Viaje(int id, Chofer chofer, Camion camion, Destino origen, Destino destino, int distancia, double tiempoEstimadoDias, int tanquesALlenar, String estado) {
        this.id = id;
        this.chofer = chofer;
        this.camion = camion;
        this.origen = origen;
        this.destino = destino;
        this.distancia = distancia;
        this.tiempoEstimadoDias = tiempoEstimadoDias;
        this.tanquesALlenar = tanquesALlenar;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Chofer getChofer() {
        return chofer;
    }

    public void setChofer(Chofer chofer) {
        this.chofer = chofer;
    }

    public Camion getCamion() {
        return camion;
    }

    public void setCamion(Camion camion) {
        this.camion = camion;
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

    public int getDistancia() {
        return distancia;
    }

    public void setDistancia(int distancia) {
        this.distancia = distancia;
    }

    public double getTiempoEstimadoDias() {
        return tiempoEstimadoDias;
    }

    public void setTiempoEstimadoDias(double tiempoEstimadoDias) {
        this.tiempoEstimadoDias = tiempoEstimadoDias;
    }

    public int getTanquesALlenar() {
        return tanquesALlenar;
    }

    public void setTanquesALlenar(int tanquesALlenar) {
        this.tanquesALlenar = tanquesALlenar;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
