package edu.usal.dao.interfaces;

import edu.usal.dominio.Camion;
import edu.usal.dominio.ChoferCamion;
import java.util.List;

public interface IChoferCamionDAO {

    boolean agregar(ChoferCamion choferCamion) throws Exception;
    boolean eliminar(ChoferCamion choferCamion) throws Exception;
    List<ChoferCamion> obtenerRelacionesPorChofer(int choferId) throws Exception;
    List<Camion> obtenerCamionesAutorizados(int choferId) throws Exception;//camione q un chofer puede manejar

}