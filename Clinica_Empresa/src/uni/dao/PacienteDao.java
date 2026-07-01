package uni.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import uni.database.AccesoDB;
import uni.entity.PacienteTo;
import uni.service.ICrudDao;

// S - Responsabilidad única: solo gestiona acceso a datos de pacientes
// D - Depende de la abstracción ICrudDao, no de implementaciones concretas
public class PacienteDao implements ICrudDao<PacienteTo> {

    // variables
    Connection cn = null;
    CallableStatement cs = null;
    ResultSet rs = null;
    String sql = "";

    @Override
    public void create(PacienteTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_insertar(?, ?, ?, ?, ?, ?, ?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdpaciente());
            cs.setString(2, o.getNombre());
            cs.setString(3, o.getDireccion());
            cs.setString(4, o.getTelefono());
            cs.setString(5, o.getEmail());
            cs.setString(6, o.getFechaNacimiento());
            cs.setString(7, o.getTipoPaciente());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public void update(PacienteTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_actualizar(?, ?, ?, ?, ?, ?, ?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdpaciente());
            cs.setString(2, o.getNombre());
            cs.setString(3, o.getDireccion());
            cs.setString(4, o.getTelefono());
            cs.setString(5, o.getEmail());
            cs.setString(6, o.getFechaNacimiento());
            cs.setString(7, o.getTipoPaciente());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public void delete(PacienteTo o) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_eliminar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, o.getIdpaciente());
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    @Override
    public PacienteTo find(Object o) throws Exception {
        PacienteTo paciente = null;
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_buscar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, (String) o);
            rs  = cs.executeQuery();
            if (rs.next()) {
                paciente = mapearFila(rs);
            }
            rs.close();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
        return paciente;
    }

    @Override
    public List<PacienteTo> readAll() throws Exception {
        List<PacienteTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_listar}";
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

    // Buscar por nombre (usa sp_paciente_buscar_nombre)
    public List<PacienteTo> readByNombre(String nombre) throws Exception {
        List<PacienteTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_buscar_nombre(?)}";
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

    // Buscar ID por nombre exacto (usa sp_paciente_codigo_por_nombre)
    public String readAll1(String nombre) throws Exception {
        String codigo = null;
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_codigo_por_nombre(?)}";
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

    // Buscar pacientes por tipo (usa sp_paciente_listar_por_tipo)
    public List<PacienteTo> readByTipo(String tipoPaciente) throws Exception {
        List<PacienteTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_listar_por_tipo(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, tipoPaciente);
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

    // Dar de baja logica (usa sp_paciente_dar_baja)
    public void darBaja(String idpaciente) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_dar_baja(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, idpaciente);
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    // Reactivar (usa sp_paciente_reactivar)
    public void reactivar(String idpaciente) throws Exception {
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_reactivar(?)}";
            cs  = cn.prepareCall(sql);
            cs.setString(1, idpaciente);
            cs.execute();
            cs.close();
        } catch (SQLException | ClassNotFoundException e) {
            throw e;
        } finally {
            cn.close();
        }
    }

    // Filtrar por estado ACTIVO/INACTIVO (usa sp_paciente_listar_por_estado)
    public List<PacienteTo> readByEstado(String estado) throws Exception {
        List<PacienteTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_listar_por_estado(?)}";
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

    // Filtrar por rango de fecha_registro (usa sp_paciente_listar_por_fecha)
    // Formato esperado: yyyy-MM-dd HH:mm:ss
    public List<PacienteTo> readByFecha(String desde, String hasta) throws Exception {
        List<PacienteTo> lista = new ArrayList<>();
        try {
            cn  = AccesoDB.getConnection();
            sql = "{call sp_paciente_listar_por_fecha(?, ?)}";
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

    // S - Método privado con única responsabilidad: mapear una fila del ResultSet
    private PacienteTo mapearFila(ResultSet rs) throws SQLException {
        PacienteTo p = new PacienteTo();
        p.setIdpaciente(rs.getString(1));
        p.setNombre(rs.getString(2));
        p.setDireccion(rs.getString(3));
        p.setTelefono(rs.getString(4));
        p.setEmail(rs.getString(5));
        p.setFechaNacimiento(rs.getString(6));
        p.setTipoPaciente(rs.getString(7));
        p.setEstado(rs.getString(8));
        p.setFechaRegistro(rs.getString(9));
        p.setFechaBaja(rs.getString(10));
        return p;
    }

    private List<PacienteTo> cargaLista(ResultSet rs) throws SQLException {
        List<PacienteTo> aux = new ArrayList<>();
        while (rs.next()) {
            aux.add(mapearFila(rs)); // reutiliza mapearFila — no duplica lógica
        }
        return aux;
    }
}