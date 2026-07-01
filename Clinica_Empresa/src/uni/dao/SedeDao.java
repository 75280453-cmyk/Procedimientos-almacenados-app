package uni.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import uni.database.AccesoDB;
import uni.entity.SedeTo;
import uni.service.ICrudDao;

// S - Responsabilidad única: solo gestiona acceso a datos de sedes
// D - Depende de la abstracción ICrudDao, no de implementaciones concretas
public class SedeDao implements ICrudDao<SedeTo> {

    // variables
    Connection cn = null;
    CallableStatement cs = null;
    ResultSet rs = null;
    String sql = "";

    @Override
    public void create(SedeTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_insertar(?, ?, ?, ?, ?, ?, ?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdsede());
            cs.setString(2, o.getNombre());
            cs.setString(3, o.getDireccion());
            cs.setString(4, o.getTelefono());
            cs.setString(5, o.getEmail());
            cs.setString(6, o.getDistrito());
            cs.setString(7, o.getCiudad());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public void update(SedeTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_actualizar(?, ?, ?, ?, ?, ?, ?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdsede());
            cs.setString(2, o.getNombre());
            cs.setString(3, o.getDireccion());
            cs.setString(4, o.getTelefono());
            cs.setString(5, o.getEmail());
            cs.setString(6, o.getDistrito());
            cs.setString(7, o.getCiudad());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public void delete(SedeTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_eliminar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdsede());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public SedeTo find(Object o) throws Exception {
        SedeTo sede = null;
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_buscar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, (String) o);
            rs  = cs.executeQuery();
            if (rs.next()) {
                sede = mapearFila(rs);
            }
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return sede;
    }

    @Override
    public List<SedeTo> readAll() throws Exception {
        List<SedeTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_listar}";
            cs  = cn.prepareCall(sql);
            rs  = cs.executeQuery();
            lista = cargaLista(rs);
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return lista;
    }

    // Buscar por nombre (usa sp_sede_buscar_nombre)
    public List<SedeTo> readByNombre(String nombre) throws Exception {
        List<SedeTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_buscar_nombre(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, nombre);
            rs  = cs.executeQuery();
            lista = cargaLista(rs);
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return lista;
    }

    // Buscar ID por nombre exacto (usa sp_sede_codigo_por_nombre)
    public String readAll1(String nombre) throws Exception {
        String codigo = null;
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_codigo_por_nombre(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, nombre);
            rs  = cs.executeQuery();
            if (rs.next()) {
                codigo = rs.getString(1);
            }
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return codigo;
    }

    // Buscar sedes por ciudad (usa sp_sede_listar_por_ciudad)
    public List<SedeTo> readByCiudad(String ciudad) throws Exception {
        List<SedeTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_listar_por_ciudad(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, ciudad);
            rs  = cs.executeQuery();
            lista = cargaLista(rs);
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return lista;
    }

    // Listar ciudades distintas registradas (usa sp_sede_listar_ciudades)
    public List<String> readCiudadesDistinct() throws Exception {
        List<String> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_listar_ciudades}";
            cs  = cn.prepareCall(sql);
            rs  = cs.executeQuery();
            while (rs.next()) {
                lista.add(rs.getString(1));
            }
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return lista;
    }

    // Dar de baja logica / cierre de sede (usa sp_sede_dar_baja)
    public void darBaja(String idsede) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_dar_baja(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, idsede);
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    // Reactivar / reapertura (usa sp_sede_reactivar)
    public void reactivar(String idsede) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_reactivar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, idsede);
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    // Filtrar por estado ACTIVO/INACTIVO (usa sp_sede_listar_por_estado)
    public List<SedeTo> readByEstado(String estado) throws Exception {
        List<SedeTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_listar_por_estado(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, estado);
            rs  = cs.executeQuery();
            lista = cargaLista(rs);
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return lista;
    }

    // Filtrar por rango de fecha_registro (usa sp_sede_listar_por_fecha)
    // Formato esperado: yyyy-MM-dd HH:mm:ss
    public List<SedeTo> readByFecha(String desde, String hasta) throws Exception {
        List<SedeTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_sede_listar_por_fecha(?, ?)}";
            cs  = cn.prepareCall(sql);
            cs.setTimestamp(1, java.sql.Timestamp.valueOf(desde));
            cs.setTimestamp(2, java.sql.Timestamp.valueOf(hasta));
            rs  = cs.executeQuery();
            lista = cargaLista(rs);
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return lista;
    }

    // S - Responsabilidad única: mapear una sola fila del ResultSet
    private SedeTo mapearFila(ResultSet rs) throws SQLException {
        SedeTo s = new SedeTo();
        s.setIdsede(rs.getString(1));
        s.setNombre(rs.getString(2));
        s.setDireccion(rs.getString(3));
        s.setTelefono(rs.getString(4));
        s.setEmail(rs.getString(5));
        s.setDistrito(rs.getString(6));
        s.setCiudad(rs.getString(7));
        s.setEstado(rs.getString(8));
        s.setFechaRegistro(rs.getString(9));
        s.setFechaBaja(rs.getString(10));
        return s;
    }

    private List<SedeTo> cargaLista(ResultSet rs) throws SQLException {
        List<SedeTo> aux = new ArrayList<>();
        while (rs.next()) {
            aux.add(mapearFila(rs)); // reutiliza mapearFila — no duplica lógica
        }
        return aux;
    }
}