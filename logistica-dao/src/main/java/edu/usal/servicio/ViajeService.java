package edu.usal.servicio;

import edu.usal.dao.factory.DistanciaFactory;
import edu.usal.dao.factory.ViajeFactory;
import edu.usal.dao.implementacion.DistanciaDAOImp;
import edu.usal.dao.implementacion.ViajeDAOImp;
import edu.usal.dao.interfaces.IDistanciaDAO;
import edu.usal.dao.interfaces.IViajeDAO;
import edu.usal.dominio.Camion;
import edu.usal.dominio.Chofer;
import edu.usal.dominio.Destino;
import edu.usal.dominio.Viaje;
import edu.usal.util.MySQLConnection;
import edu.usal.util.PropertiesUtil;
import java.sql.Connection;
import java.util.List;

/** este tmb tiene dos --> ACA tengo distancia */
public class ViajeService {

    private final IViajeDAO viajeDAO;
    private final IDistanciaDAO distanciaDAO;

    public ViajeService() {
        PropertiesUtil propUtil = PropertiesUtil.getInstancia();
        this.viajeDAO = ViajeFactory.getViajeDAO(propUtil.getProperty("viaje.dao"));
        this.distanciaDAO = DistanciaFactory.getDistanciaDAO(propUtil.getProperty("distancia.dao"));
    }

    public boolean agregar(Viaje viaje) throws Exception{

        Connection connection = MySQLConnection.getConnection();
        ((ViajeDAOImp) viajeDAO).setConnection(connection);

        try{
            connection.setAutoCommit(false);
            boolean exito = viajeDAO.agregar(viaje);
            connection.commit();
            return exito;
        }catch(Exception e){
            connection.rollback();
            throw e;
        }finally{
            connection.setAutoCommit(true);
        }
    }

    public boolean actualizar(Viaje viaje) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ViajeDAOImp) viajeDAO).setConnection(connection);

        try {
            connection.setAutoCommit(false);
            boolean exito = viajeDAO.actualizar(viaje);
            connection.commit();
            return exito;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.close();
        }
    }

    public boolean eliminar(Viaje viaje) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ViajeDAOImp) viajeDAO).setConnection(connection);

        try {
            connection.setAutoCommit(false);
            boolean exito = viajeDAO.eliminar(viaje);
            connection.commit();
            return exito;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.close();
        }
    }

    public Viaje buscarPorId(int id) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ViajeDAOImp) viajeDAO).setConnection(connection);

        try {
            return viajeDAO.buscarPorId(id);
        } finally {
            connection.close();
        }
    }

    public List<Viaje> obtenerTodos() throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ViajeDAOImp) viajeDAO).setConnection(connection);

        try {
            return viajeDAO.obtenerTodos();
        } finally {
            connection.close();
        }
    }

    public List<Viaje> obtenerViajesAsignados(int choferId) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((ViajeDAOImp) viajeDAO).setConnection(connection);

        try {
            return viajeDAO.obtenerViajesAsignados(choferId);
        } finally {
            connection.close();
        }
    }

    /**para calcular las distanccias con el tiempo para sacar los tanques y devuelve el viaje completo*/
    public Viaje calcularYPrepararViaje(Chofer chofer, Camion camion, Destino origen, Destino destino, String estado) throws Exception {
        Connection connection = MySQLConnection.getConnection();
        ((DistanciaDAOImp) distanciaDAO).setConnection(connection);

        try {
            // obtengo dist
            int distanciaKm = distanciaDAO.buscarKilometros(origen.getId(), destino.getId());

            if (distanciaKm == 0) {
                throw new Exception("Distancia no definida para la ruta: " + origen.getNombre() + " a " + destino.getNombre());
            }

            //calculo el tiempo, son 200km por dia
            double tiempoEstimadoDias = (double) distanciaKm / 200.0;

            // saco los tanques
            double litrosTotales = distanciaKm * camion.getConsumoPorKm();
            int tanquesALlenar = (int) Math.ceil(litrosTotales / camion.getCapacidadNafta());

            // devuelvo el viaje completito
            return new Viaje(
                    0, chofer, camion, origen, destino,
                    distanciaKm,
                    tiempoEstimadoDias,
                    tanquesALlenar,
                    estado
            );
        } finally {
            connection.close();
        }
    }

}