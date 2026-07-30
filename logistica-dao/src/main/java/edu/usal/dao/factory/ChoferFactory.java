package edu.usal.dao.factory;

import edu.usal.dao.implementacion.ChoferDAOImp;
import edu.usal.dao.interfaces.IChoferDAO;
import edu.usal.excepciones.ConfigException;

public class ChoferFactory {

    private ChoferFactory() {}

    public static IChoferDAO getChoferDAO(String tipo) {
        switch (tipo.toLowerCase()) {
            case "jdbc":
                return ChoferDAOImp.getInstance();
            default:
                throw new ConfigException("Tipo de implementacion de Chofer DAO no valido: " + tipo);
        }
    }
}