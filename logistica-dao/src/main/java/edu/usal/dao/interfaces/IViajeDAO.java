package edu.usal.dao.interfaces;

import edu.usal.dominio.Viaje;
import java.util.List;

public interface IViajeDAO {

    boolean agregar(Viaje viaje) throws Exception;
    boolean actualizar(Viaje viaje) throws Exception;
    boolean eliminar(Viaje viaje) throws Exception;
    Viaje buscarPorId(int id) throws Exception;
    List<Viaje> obtenerTodos() throws Exception;
    List<Viaje> obtenerViajesAsignados(int choferId) throws Exception;//asignados a un chofer

}