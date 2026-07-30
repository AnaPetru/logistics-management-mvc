package edu.usal.dao.factory;

import edu.usal.dao.implementacion.DestinoDAOImp;
import edu.usal.dao.interfaces.IDestinoDAO;
import edu.usal.excepciones.ConfigException;

public class DestinoFactory {

    private DestinoFactory() {}

    public static IDestinoDAO getDestinoDAO(String tipo) {
        switch (tipo.toLowerCase()) {
            case "jdbc":
                return DestinoDAOImp.getInstance();
            default:
                throw new ConfigException("Tipo de implementacion de Destino DAO no valido: " + tipo);
        }
    }
}
