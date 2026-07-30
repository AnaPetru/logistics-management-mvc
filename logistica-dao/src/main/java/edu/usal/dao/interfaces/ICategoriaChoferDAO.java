package edu.usal.dao.interfaces;

import edu.usal.dominio.CategoriaChofer;

import java.util.List;

public interface ICategoriaChoferDAO {

    CategoriaChofer buscarPorId(int id) throws Exception;
    List<CategoriaChofer> obtenerTodos() throws Exception;
}
