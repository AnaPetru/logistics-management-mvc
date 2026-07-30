package edu.usal.dao.factory;

import edu.usal.dao.implementacion.DistanciaDAOImp;
import edu.usal.dao.interfaces.IDistanciaDAO;
import edu.usal.excepciones.ConfigException;

public class DistanciaFactory {

    private DistanciaFactory() {}

    public static IDistanciaDAO getDistanciaDAO(String tipo) {
        switch (tipo.toLowerCase()) {
            case "jdbc":
                return DistanciaDAOImp.getInstance();
            default:
                throw new ConfigException("Tipo de implementacion de Distancia DAO no valido: " + tipo);
        }
    }
}
