package uni.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import uni.database.AccesoDB;
import uni.entity.MedicoTo;
import uni.service.ICrudDao;

// S - Responsabilidad única: solo gestiona acceso a datos de médicos
// D - Depende de la abstracción ICrudDao, no de implementaciones concretas
public class MedicoDao implements ICrudDao<MedicoTo> {

    // variables
    Connection cn = null;
    CallableStatement cs = null;
    ResultSet rs = null;
    String sql = "";

    @Override
    public void create(MedicoTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_insertar(?, ?, ?, ?, ?, ?, ?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdmedico());
            cs.setString(2, o.getNombre());
            cs.setString(3, o.getDireccion());
            cs.setString(4, o.getTelefono());
            cs.setString(5, o.getEmail());
            cs.setString(6, o.getCmp());
            cs.setString(7, o.getIdespecialidad());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public void update(MedicoTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_actualizar(?, ?, ?, ?, ?, ?, ?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdmedico());
            cs.setString(2, o.getNombre());
            cs.setString(3, o.getDireccion());
            cs.setString(4, o.getTelefono());
            cs.setString(5, o.getEmail());
            cs.setString(6, o.getCmp());
            cs.setString(7, o.getIdespecialidad());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public void delete(MedicoTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_eliminar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdmedico());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public MedicoTo find(Object o) throws Exception {
        MedicoTo medico = null;
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_buscar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, (String) o);
            rs  = cs.executeQuery();
            if (rs.next()) {
                medico = mapearFila(rs);
            }
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return medico;
    }

    @Override
    public List<MedicoTo> readAll() throws Exception {
        List<MedicoTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_listar}";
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

    // Buscar por nombre (usa sp_medico_buscar_nombre)
    public List<MedicoTo> readByNombre(String nombre) throws Exception {
        List<MedicoTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_buscar_nombre(?)}";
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

    // Buscar ID por nombre exacto (usa sp_medico_codigo_por_nombre)
    public String readAll1(String nombre) throws Exception {
        String codigo = null;
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_codigo_por_nombre(?)}";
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

    // Buscar médicos por especialidad (usa sp_medico_listar_por_especialidad)
    public List<MedicoTo> readByEspecialidad(String idespecialidad) throws Exception {
        List<MedicoTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_listar_por_especialidad(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, idespecialidad);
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

    // Dar de baja logica / despedir (usa sp_medico_dar_baja)
    public void darBaja(String idmedico) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_dar_baja(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, idmedico);
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    // Reactivar / recontratar (usa sp_medico_reactivar)
    public void reactivar(String idmedico) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_reactivar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, idmedico);
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    // Filtrar por estado ACTIVO/INACTIVO (usa sp_medico_listar_por_estado)
    public List<MedicoTo> readByEstado(String estado) throws Exception {
        List<MedicoTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_listar_por_estado(?)}";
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

    // Filtrar por rango de fecha_registro (usa sp_medico_listar_por_fecha)
    // Formato esperado: yyyy-MM-dd HH:mm:ss
    public List<MedicoTo> readByFecha(String desde, String hasta) throws Exception {
        List<MedicoTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_medico_listar_por_fecha(?, ?)}";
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
    private MedicoTo mapearFila(ResultSet rs) throws SQLException {
        MedicoTo m = new MedicoTo();
        m.setIdmedico(rs.getString(1));
        m.setNombre(rs.getString(2));
        m.setDireccion(rs.getString(3));
        m.setTelefono(rs.getString(4));
        m.setEmail(rs.getString(5));
        m.setCmp(rs.getString(6));
        m.setIdespecialidad(rs.getString(7));
        m.setEstado(rs.getString(8));
        m.setFechaRegistro(rs.getString(9));
        m.setFechaBaja(rs.getString(10));
        return m;
    }

    private List<MedicoTo> cargaLista(ResultSet rs) throws SQLException {
        List<MedicoTo> aux = new ArrayList<>();
        while (rs.next()) {
            aux.add(mapearFila(rs)); // reutiliza mapearFila — no duplica lógica
        }
        return aux;
    }
}