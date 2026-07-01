package uni.formularios;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import uni.entity.SedeTo;
import uni.dao.SedeDao;

public class SedeManView extends javax.swing.JFrame {

    private SedeDao sedeDao = new SedeDao();

    private javax.swing.JLabel lblIdSede, lblNombre, lblDireccion, lblTelefono, lblEmail, lblDistrito, lblCiudad;
    private javax.swing.JTextField txtIdSede, txtNombre, txtDireccion, txtTelefono, txtEmail, txtDistrito, txtCiudad;
    private javax.swing.JButton btnAdicionar, btnModificar, btnEliminar, btnBuscar, btnCerrar;
    private javax.swing.JButton btnDarBaja, btnReactivar;

    // Componentes del panel de filtro
    private javax.swing.JLabel lblFiltro, lblTotal;
    private javax.swing.JComboBox<String> cboFiltroCiudad;
    private JTable tblResultados;
    private DefaultTableModel modeloTabla;

    // Filtro por estado: ACTIVO = abierta, INACTIVO = cerrada/en bancarrota
    private javax.swing.JLabel lblFiltroEstado;
    private javax.swing.JComboBox<String> cboFiltroEstado;

    // Filtro por rango de fecha de apertura (fecha_registro)
    private javax.swing.JLabel lblFiltroFecha, lblDesde, lblHasta;
    private javax.swing.JTextField txtDesde, txtHasta;
    private javax.swing.JButton btnFiltrarFecha, btnLimpiarFiltroFecha;

    public SedeManView() {
        initComponents();
        cargarCiudades();
        filtrar();
    }

    private void initComponents() {
        setTitle("MANTENIMIENTO DE SEDES");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(true);
        setSize(1020, 420);

        lblIdSede    = new javax.swing.JLabel("Codigo");
        txtIdSede    = new javax.swing.JTextField();
        lblNombre    = new javax.swing.JLabel("Nombre");
        txtNombre    = new javax.swing.JTextField();
        lblDireccion = new javax.swing.JLabel("Direccion");
        txtDireccion = new javax.swing.JTextField();
        lblTelefono  = new javax.swing.JLabel("Telefono");
        txtTelefono  = new javax.swing.JTextField();
        lblEmail     = new javax.swing.JLabel("Email");
        txtEmail     = new javax.swing.JTextField();
        lblDistrito  = new javax.swing.JLabel("Distrito");
        txtDistrito  = new javax.swing.JTextField();
        lblCiudad    = new javax.swing.JLabel("Ciudad");
        txtCiudad    = new javax.swing.JTextField();

        btnAdicionar = new javax.swing.JButton("Adicionar");
        btnModificar = new javax.swing.JButton("Modificar");
        btnEliminar  = new javax.swing.JButton("Eliminar");
        btnBuscar    = new javax.swing.JButton("Buscar");
        btnCerrar    = new javax.swing.JButton("Cerrar");
        btnDarBaja   = new javax.swing.JButton("Cerrar Sede");
        btnReactivar = new javax.swing.JButton("Reabrir Sede");

        btnAdicionar.addActionListener(evt -> btnAdicionarActionPerformed(evt));
        btnModificar.addActionListener(evt -> btnModificarActionPerformed(evt));
        btnEliminar.addActionListener(evt -> btnEliminarActionPerformed(evt));
        btnBuscar.addActionListener(evt -> btnBuscarActionPerformed(evt));
        btnCerrar.addActionListener(evt -> btnCerrarActionPerformed(evt));
        btnDarBaja.addActionListener(evt -> btnDarBajaActionPerformed(evt));
        btnReactivar.addActionListener(evt -> btnReactivarActionPerformed(evt));

        javax.swing.JPanel panelForm = new javax.swing.JPanel(new java.awt.GridLayout(7, 2, 8, 8));
        panelForm.add(lblIdSede);    panelForm.add(txtIdSede);
        panelForm.add(lblNombre);    panelForm.add(txtNombre);
        panelForm.add(lblDireccion); panelForm.add(txtDireccion);
        panelForm.add(lblTelefono);  panelForm.add(txtTelefono);
        panelForm.add(lblEmail);     panelForm.add(txtEmail);
        panelForm.add(lblDistrito);  panelForm.add(txtDistrito);
        panelForm.add(lblCiudad);    panelForm.add(txtCiudad);

        javax.swing.JPanel panelBotones = new javax.swing.JPanel(new java.awt.FlowLayout());
        panelBotones.add(btnAdicionar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnDarBaja);
        panelBotones.add(btnReactivar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnCerrar);

        // ---- Panel de filtro por ciudad ----
        lblFiltro       = new javax.swing.JLabel("Filtrar por Ciudad:");
        cboFiltroCiudad = new javax.swing.JComboBox<>();
        cboFiltroCiudad.addActionListener(evt -> filtrar());

        // ---- Panel de filtro por estado (abierta / cerrada) ----
        lblFiltroEstado = new javax.swing.JLabel("Filtrar por Estado:");
        cboFiltroEstado = new javax.swing.JComboBox<>(new String[]{"TODOS", "ACTIVO", "INACTIVO"});
        cboFiltroEstado.addActionListener(evt -> filtrar());

        // ---- Panel de filtro por rango de fecha de apertura ----
        lblFiltroFecha = new javax.swing.JLabel("Filtrar por Fecha de Apertura:");
        lblDesde = new javax.swing.JLabel("Desde (yyyy-MM-dd HH:mm:ss)");
        txtDesde = new javax.swing.JTextField();
        lblHasta = new javax.swing.JLabel("Hasta (yyyy-MM-dd HH:mm:ss)");
        txtHasta = new javax.swing.JTextField();
        btnFiltrarFecha = new javax.swing.JButton("Filtrar por Fecha");
        btnLimpiarFiltroFecha = new javax.swing.JButton("Quitar Filtro Fecha");
        btnFiltrarFecha.addActionListener(evt -> btnFiltrarFechaActionPerformed(evt));
        btnLimpiarFiltroFecha.addActionListener(evt -> { txtDesde.setText(""); txtHasta.setText(""); filtrar(); });

        modeloTabla = new DefaultTableModel(
                new Object[]{"Codigo", "Nombre", "Distrito", "Ciudad", "Estado", "Fecha Registro", "Fecha Baja"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tblResultados = new JTable(modeloTabla);

        lblTotal = new javax.swing.JLabel("Total: 0");

        javax.swing.JPanel panelFiltroCiudad = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
        panelFiltroCiudad.add(lblFiltro, java.awt.BorderLayout.WEST);
        panelFiltroCiudad.add(cboFiltroCiudad, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel panelFiltroEstado = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
        panelFiltroEstado.add(lblFiltroEstado, java.awt.BorderLayout.WEST);
        panelFiltroEstado.add(cboFiltroEstado, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel panelFiltroFecha = new javax.swing.JPanel(new java.awt.GridLayout(5, 1, 3, 3));
        panelFiltroFecha.add(lblFiltroFecha);
        panelFiltroFecha.add(lblDesde);
        panelFiltroFecha.add(txtDesde);
        panelFiltroFecha.add(lblHasta);
        panelFiltroFecha.add(txtHasta);

        javax.swing.JPanel panelBotonesFecha = new javax.swing.JPanel(new java.awt.FlowLayout());
        panelBotonesFecha.add(btnFiltrarFecha);
        panelBotonesFecha.add(btnLimpiarFiltroFecha);

        javax.swing.JPanel panelFiltroTop = new javax.swing.JPanel();
        panelFiltroTop.setLayout(new javax.swing.BoxLayout(panelFiltroTop, javax.swing.BoxLayout.Y_AXIS));
        panelFiltroTop.add(panelFiltroCiudad);
        panelFiltroTop.add(panelFiltroEstado);
        panelFiltroTop.add(panelFiltroFecha);
        panelFiltroTop.add(panelBotonesFecha);

        javax.swing.JPanel panelFiltro = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
        panelFiltro.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        panelFiltro.setPreferredSize(new java.awt.Dimension(380, 0));
        panelFiltro.add(panelFiltroTop, java.awt.BorderLayout.NORTH);
        panelFiltro.add(new javax.swing.JScrollPane(tblResultados), java.awt.BorderLayout.CENTER);
        panelFiltro.add(lblTotal, java.awt.BorderLayout.SOUTH);

        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));
        getContentPane().add(panelForm, java.awt.BorderLayout.CENTER);
        getContentPane().add(panelBotones, java.awt.BorderLayout.SOUTH);
        getContentPane().add(panelFiltro, java.awt.BorderLayout.EAST);

        pack();
        setSize(1020, 420);
    }

    // Carga las ciudades distintas registradas para el combo de filtro
    private void cargarCiudades() {
        try {
            List<String> ciudades = sedeDao.readCiudadesDistinct();
            cboFiltroCiudad.removeAllItems();
            cboFiltroCiudad.addItem("TODOS");
            for (String c : ciudades) {
                cboFiltroCiudad.addItem(c);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar ciudades: " + ex.getMessage());
        }
    }

    // Consulta el DAO segun estado / ciudad elegidos
    // Prioridad: si hay estado != TODOS se usa ese filtro (abiertas/cerradas), si no, filtra por ciudad
    private void filtrar() {
        try {
            String estado = (String) cboFiltroEstado.getSelectedItem();
            String ciudad = (String) cboFiltroCiudad.getSelectedItem();
            List<SedeTo> lista;

            if (estado != null && !estado.equals("TODOS")) {
                lista = sedeDao.readByEstado(estado);
            } else if (ciudad == null || ciudad.equals("TODOS")) {
                lista = sedeDao.readAll();
            } else {
                lista = sedeDao.readByCiudad(ciudad);
            }
            cargarTabla(lista);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al filtrar: " + ex.getMessage());
        }
    }

    private void btnFiltrarFechaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String desde = txtDesde.getText().trim();
            String hasta = txtHasta.getText().trim();
            if (desde.isEmpty() || hasta.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese fecha 'Desde' y 'Hasta' (formato yyyy-MM-dd HH:mm:ss)");
                return;
            }
            List<SedeTo> lista = sedeDao.readByFecha(desde, hasta);
            cargarTabla(lista);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al filtrar por fecha: " + ex.getMessage()
                    + "\nUse el formato yyyy-MM-dd HH:mm:ss");
        }
    }

    private void cargarTabla(List<SedeTo> lista) {
        modeloTabla.setRowCount(0);
        for (SedeTo s : lista) {
            modeloTabla.addRow(new Object[]{
                s.getIdsede(), s.getNombre(), s.getDistrito(), s.getCiudad(),
                s.getEstado(), s.getFechaRegistro(), s.getFechaBaja()
            });
        }
        lblTotal.setText("Total: " + lista.size());
    }

    private SedeTo recogerDatos() {
        SedeTo s = new SedeTo();
        s.setIdsede(txtIdSede.getText().trim());
        s.setNombre(txtNombre.getText().trim());
        s.setDireccion(txtDireccion.getText().trim());
        s.setTelefono(txtTelefono.getText().trim());
        s.setEmail(txtEmail.getText().trim());
        s.setDistrito(txtDistrito.getText().trim());
        s.setCiudad(txtCiudad.getText().trim());
        return s;
    }

    private void limpiarCampos() {
        txtIdSede.setText("");
        txtNombre.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtDistrito.setText("");
        txtCiudad.setText("");
    }

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdSede.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Codigo y Nombre son obligatorios");
                return;
            }
            sedeDao.create(recogerDatos());
            JOptionPane.showMessageDialog(this, "Sede registrada correctamente");
            limpiarCampos();
            cargarCiudades();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al adicionar: " + ex.getMessage());
        }
    }

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdSede.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo de la sede a modificar");
                return;
            }
            sedeDao.update(recogerDatos());
            JOptionPane.showMessageDialog(this, "Sede modificada correctamente");
            limpiarCampos();
            cargarCiudades();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al modificar: " + ex.getMessage());
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdSede.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo de la sede a eliminar");
                return;
            }
            int resp = JOptionPane.showConfirmDialog(this,
                    "Esto elimina el registro FISICAMENTE de la base de datos.\n"
                    + "Si la sede cerro o quebro pero quieres conservar su historial,\n"
                    + "usa el boton 'Cerrar Sede' en su lugar.\n\n"
                    + "Esta seguro de eliminar esta sede?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                sedeDao.delete(recogerDatos());
                JOptionPane.showMessageDialog(this, "Sede eliminada correctamente");
                limpiarCampos();
                cargarCiudades();
                filtrar();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
        }
    }

    // Baja logica: la sede cerro / quebro, se conserva su historial
    private void btnDarBajaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdSede.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo de la sede a cerrar");
                return;
            }
            int resp = JOptionPane.showConfirmDialog(this, "Marcar esta sede como cerrada (INACTIVO)?",
                    "Confirmar cierre", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                sedeDao.darBaja(codigo);
                JOptionPane.showMessageDialog(this, "Sede cerrada correctamente");
                limpiarCampos();
                filtrar();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cerrar la sede: " + ex.getMessage());
        }
    }

    // Reactivar: la sede reabre
    private void btnReactivarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdSede.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo de la sede a reabrir");
                return;
            }
            sedeDao.reactivar(codigo);
            JOptionPane.showMessageDialog(this, "Sede reabierta correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al reabrir la sede: " + ex.getMessage());
        }
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdSede.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un codigo para buscar");
                return;
            }
            SedeTo s = sedeDao.find(codigo);
            if (s == null) {
                JOptionPane.showMessageDialog(this, "No se encontro la sede con codigo " + codigo);
                return;
            }
            txtNombre.setText(s.getNombre());
            txtDireccion.setText(s.getDireccion());
            txtTelefono.setText(s.getTelefono());
            txtEmail.setText(s.getEmail());
            txtDistrito.setText(s.getDistrito());
            txtCiudad.setText(s.getCiudad());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al buscar: " + ex.getMessage());
        }
    }

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(SedeManView.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new SedeManView().setVisible(true);
        });
    }
}