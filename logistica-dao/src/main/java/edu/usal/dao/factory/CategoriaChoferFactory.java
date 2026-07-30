package edu.usal.dao.factory;

import edu.usal.dao.implementacion.CategoriaChoferDAOImp;
import edu.usal.dao.interfaces.ICategoriaChoferDAO;
import edu.usal.excepciones.ConfigException;

public class CategoriaChoferFactory {

    private CategoriaChoferFactory() {}

    public static ICategoriaChoferDAO getCategoriaChoferDAO(String tipo) {
        switch (tipo.toLowerCase()) {
            case "jdbc":
                return CategoriaChoferDAOImp.getInstance();
            default:
                throw new ConfigException("Tipo de implementacion de CategoriaChofer DAO no valido: " + tipo);
        }
    }
}