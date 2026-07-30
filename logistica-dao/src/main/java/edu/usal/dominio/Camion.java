package edu.usal.dominio;

import java.util.Objects;

public class Camion {

    private int id;
    private String dominio;
    private String marca;
    private String modelo;
    private double toneladasMaximas;
    private int capacidadNafta;
    private double consumoPorKm;

    public Camion() {
    }

    public Camion(int id, String dominio, String marca, String modelo, double toneladas_maximas, int capacidadNafta, double consumoPorKm) {
        this.id = id;
        this.dominio = dominio;
        this.marca = marca;
        this.modelo = modelo;
        this.toneladasMaximas = toneladas_maximas;
        this.capacidadNafta = capacidadNafta;
        this.consumoPorKm = consumoPorKm;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDominio() {
        return dominio;
    }

    public void setDominio(String dominio) {
        this.dominio = dominio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getToneladasMaximas() {
        return toneladasMaximas;
    }

    public void setToneladasMaximas(double toneladasMaximas) {
        this.toneladasMaximas = toneladasMaximas;
    }

    public int getCapacidadNafta() {
        return capacidadNafta;
    }

    public void setCapacidadNafta(int capacidadNafta) {
        this.capacidadNafta = capacidadNafta;
    }

    public double getConsumoPorKm() {
        return consumoPorKm;
    }

    public void setConsumoPorKm(double consumoPorKm) {
        this.consumoPorKm = consumoPorKm;
    }

    /**necesito para que el metodo del servicio compare bien las listas de
     * camiones autirizados y disponibles
     */

    @Override
    public boolean equals(Object o) {
        // si es mismo objeto en memoria son iguales
        if (this == o) return true;
        // si es nulo o de otra clase no son iguales
        if (o == null || getClass() != o.getClass()) return false;
        // casteo y comparo por id
        Camion camion = (Camion) o;
        return id == camion.id;
    }

    @Override
    public int hashCode() {
        // ganera un hashCode basado en el ID
        return Objects.hash(id);
    }
}
