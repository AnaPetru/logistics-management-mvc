package edu.usal.dao.interfaces;

import edu.usal.dominio.Destino;
import java.util.List;

public interface IDestinoDAO {

    Destino buscarPorId(int id) throws Exception;
    Destino buscarPorNombre(String nombre) throws Exception;
    List<Destino> obtenerTodos() throws Exception;

}