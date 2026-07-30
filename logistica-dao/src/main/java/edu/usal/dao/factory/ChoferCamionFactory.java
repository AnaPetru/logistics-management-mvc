package edu.usal.dao.factory;

import edu.usal.dao.implementacion.ChoferCamionDAOImp;
import edu.usal.dao.interfaces.IChoferCamionDAO;
import edu.usal.excepciones.ConfigException;

public class ChoferCamionFactory {

    private ChoferCamionFactory() {}

    public static IChoferCamionDAO getChoferCamionDAO(String tipo) {
        switch (tipo.toLowerCase()) {
            case "jdbc":
                return ChoferCamionDAOImp.getInstance();
            default:
                throw new ConfigException("Tipo de implementacion de ChoferCamion DAO no valido: " + tipo);
        }
    }
}
