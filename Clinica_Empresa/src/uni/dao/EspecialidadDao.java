package uni.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import uni.database.AccesoDB;
import uni.entity.EspecialidadTo;
import uni.service.ICrudDao;

// S - Responsabilidad única: solo gestiona acceso a datos de especialidades
// D - Depende de la abstracción ICrudDao, no de implementaciones concretas
public class EspecialidadDao implements ICrudDao<EspecialidadTo> {

    // variables
    Connection cn = null;
    CallableStatement cs = null;
    ResultSet rs = null;
    String sql = "";

    @Override
    public void create(EspecialidadTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_insertar(?, ?, ?, ?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdespecialidad());
            cs.setString(2, o.getNombre());
            cs.setString(3, o.getDescripcion());
            cs.setString(4, o.getArea());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public void update(EspecialidadTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_actualizar(?, ?, ?, ?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdespecialidad());
            cs.setString(2, o.getNombre());
            cs.setString(3, o.getDescripcion());
            cs.setString(4, o.getArea());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public void delete(EspecialidadTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_eliminar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdespecialidad());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public EspecialidadTo find(Object o) throws Exception {
        EspecialidadTo especialidad = null;
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_buscar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, (String) o);
            rs  = cs.executeQuery();
            if (rs.next()) {
                especialidad = mapearFila(rs);
            }
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return especialidad;
    }

    @Override
    public List<EspecialidadTo> readAll() throws Exception {
        List<EspecialidadTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_listar}";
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

    // Buscar por nombre (usa sp_especialidad_buscar_nombre)
    public List<EspecialidadTo> readByNombre(String nombre) throws Exception {
        List<EspecialidadTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_buscar_nombre(?)}";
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

    // Buscar ID por nombre exacto (usa sp_especialidad_codigo_por_nombre)
    public String readAll1(String nombre) throws Exception {
        String codigo = null;
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_codigo_por_nombre(?)}";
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

    // Buscar especialidades por area (usa sp_especialidad_listar_por_area)
    public List<EspecialidadTo> readByArea(String area) throws Exception {
        List<EspecialidadTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_listar_por_area(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, area);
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

    // Dar de baja logica (usa sp_especialidad_dar_baja)
    public void darBaja(String idespecialidad) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_dar_baja(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, idespecialidad);
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    // Reactivar (usa sp_especialidad_reactivar)
    public void reactivar(String idespecialidad) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_reactivar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, idespecialidad);
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    // Filtrar por estado ACTIVO/INACTIVO (usa sp_especialidad_listar_por_estado)
    public List<EspecialidadTo> readByEstado(String estado) throws Exception {
        List<EspecialidadTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_listar_por_estado(?)}";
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

    // Filtrar por rango de fecha_registro (usa sp_especialidad_listar_por_fecha)
    // Formato esperado: yyyy-MM-dd HH:mm:ss
    public List<EspecialidadTo> readByFecha(String desde, String hasta) throws Exception {
        List<EspecialidadTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_especialidad_listar_por_fecha(?, ?)}";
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
    private EspecialidadTo mapearFila(ResultSet rs) throws SQLException {
        EspecialidadTo e = new EspecialidadTo();
        e.setIdespecialidad(rs.getString(1));
        e.setNombre(rs.getString(2));
        e.setDescripcion(rs.getString(3));
        e.setArea(rs.getString(4));
        e.setEstado(rs.getString(5));
        e.setFechaRegistro(rs.getString(6));
        e.setFechaBaja(rs.getString(7));
        return e;
    }

    private List<EspecialidadTo> cargaLista(ResultSet rs) throws SQLException {
        List<EspecialidadTo> aux = new ArrayList<>();
        while (rs.next()) {
            aux.add(mapearFila(rs)); // reutiliza mapearFila — no duplica lógica
        }
        return aux;
    }
}