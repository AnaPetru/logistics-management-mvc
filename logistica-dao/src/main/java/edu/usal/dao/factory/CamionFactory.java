package edu.usal.dao.factory;

import edu.usal.dao.implementacion.CamionDAOImp;
import edu.usal.dao.interfaces.ICamionDAO;
import edu.usal.excepciones.ConfigException;

public class CamionFactory {

    private CamionFactory() {}

    public static ICamionDAO getCamionDAO(String tipo) {
        switch (tipo.toLowerCase()) {
            case "jdbc":
                return CamionDAOImp.getInstance();
            default:
                throw new ConfigException("Tipo de implementacion de Camion DAO no valido: " + tipo);
        }
    }
}