package edu.usal.dao.factory;

import edu.usal.dao.implementacion.ViajeDAOImp;
import edu.usal.dao.interfaces.IViajeDAO;
import edu.usal.excepciones.ConfigException;

public class ViajeFactory {

    private ViajeFactory() {}

    public static IViajeDAO getViajeDAO(String tipo) {
        switch (tipo.toLowerCase()) {
            case "jdbc":
                return ViajeDAOImp.getInstance();
            default:
                throw new ConfigException("Tipo de implementacion de Viaje DAO no valido: " + tipo);
        }
    }
}