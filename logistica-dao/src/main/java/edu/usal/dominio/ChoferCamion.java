package edu.usal.dominio;

public class ChoferCamion {

    private int id;
    private Chofer chofer;
    private Camion camion;

    public ChoferCamion() {
    }

    public ChoferCamion(int id, Chofer chofer, Camion camion) {
        this.id = id;
        this.chofer = chofer;
        this.camion = camion;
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
}
