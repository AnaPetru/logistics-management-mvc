package edu.usal.dao.factory;

import edu.usal.dao.implementacion.UsuarioDAOImp;
import edu.usal.dao.interfaces.IUsuarioDAO;
import edu.usal.excepciones.ConfigException;

public class UsuarioFactory {

    private UsuarioFactory() {}

    public static IUsuarioDAO getUsuarioDAO(String tipo) {
        switch (tipo.toLowerCase()) {
            case "jdbc":
                return UsuarioDAOImp.getInstance();
            default:
                throw new ConfigException("Tipo de implementacion de Usuario DAO no valido: " + tipo);
        }
    }
}