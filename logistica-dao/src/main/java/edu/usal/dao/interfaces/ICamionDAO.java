package edu.usal.dao.interfaces;

import edu.usal.dominio.Camion;
import java.util.List;

public interface ICamionDAO {


    boolean agregar(Camion camion) throws Exception;
    boolean eliminar(Camion camion) throws Exception;
    boolean actualizar(Camion camion) throws Exception;
    Camion buscarPorId(int id) throws Exception;
    Camion buscarPorDominio(String dominio) throws Exception;
    List<Camion> obtenerTodos() throws Exception;

    // necesito para la carga de viaje ( los Camiones que NO están en viaje)
    List<Camion> obtenerDisponibles() throws Exception;
}