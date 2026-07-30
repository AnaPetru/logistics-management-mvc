package edu.usal.dao.interfaces;

import edu.usal.dominio.Chofer;
import java.util.List;

public interface IChoferDAO {

    boolean agregar(Chofer chofer) throws Exception;
    boolean eliminar(Chofer chofer) throws Exception;
    boolean actualizar(Chofer chofer) throws Exception;
    Chofer buscarPorId(int id) throws Exception;

    Chofer buscarPorDNI(String dni) throws Exception;//aca uso callable statement

    List<Chofer> obtenerTodos() throws Exception;

}