package edu.usal.util;

import edu.usal.excepciones.ConexionException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConnection {

    public static Connection getConnection(){
        Connection connection;

        try {
            //cargar driver
            Class.forName(PropertiesUtil.getInstancia().getProperty("db.driver"));
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        String host = PropertiesUtil.getInstancia().getProperty("db.host");
        String port = PropertiesUtil.getInstancia().getProperty("db.port");
        String name = PropertiesUtil.getInstancia().getProperty("db.name");
        String url = "jdbc:mysql://" + host + ":" + port + "/" + name;
        String user = PropertiesUtil.getInstancia().getProperty("db.usuario");
        String password = PropertiesUtil.getInstancia().getProperty("db.password");

        //crear connection
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new ConexionException("Error al crear la conexion a la BD",e);
        }

        return connection;
    }

}