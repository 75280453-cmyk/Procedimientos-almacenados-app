package uni.formularios;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import uni.entity.PacienteTo;
import uni.dao.PacienteDao;

public class PacienteManView extends javax.swing.JFrame {

    private PacienteDao pacienteDao = new PacienteDao();

    private javax.swing.JLabel lblIdPaciente, lblNombre, lblDireccion, lblTelefono, lblEmail, lblFechaNacimiento, lblTipoPaciente;
    private javax.swing.JTextField txtIdPaciente, txtNombre, txtDireccion, txtTelefono, txtEmail, txtFechaNacimiento;
    private javax.swing.JComboBox<String> cboTipoPaciente;
    private javax.swing.JButton btnAdicionar, btnModificar, btnEliminar, btnBuscar, btnCerrar;
    private javax.swing.JButton btnDarBaja, btnReactivar;

    // Componentes del panel de filtro
    private javax.swing.JLabel lblFiltro, lblTotal;
    private javax.swing.JComboBox<String> cboFiltroTipo;
    private JTable tblResultados;
    private DefaultTableModel modeloTabla;

    // Filtro por estado (ACTIVO/INACTIVO)
    private javax.swing.JLabel lblFiltroEstado;
    private javax.swing.JComboBox<String> cboFiltroEstado;

    // Filtro por rango de fecha de alta (fecha_registro = cuando se registro el paciente)
    private javax.swing.JLabel lblFiltroFecha, lblDesde, lblHasta;
    private javax.swing.JTextField txtDesde, txtHasta;
    private javax.swing.JButton btnFiltrarFecha, btnLimpiarFiltroFecha;

    public PacienteManView() {
        initComponents();
        filtrar();
    }

    private void initComponents() {
        setTitle("MANTENIMIENTO DE PACIENTES");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(true);
        setSize(1020, 420);

        lblIdPaciente      = new javax.swing.JLabel("Codigo");
        txtIdPaciente      = new javax.swing.JTextField();
        lblNombre          = new javax.swing.JLabel("Nombre");
        txtNombre          = new javax.swing.JTextField();
        lblDireccion       = new javax.swing.JLabel("Direccion");
        txtDireccion       = new javax.swing.JTextField();
        lblTelefono        = new javax.swing.JLabel("Telefono");
        txtTelefono        = new javax.swing.JTextField();
        lblEmail           = new javax.swing.JLabel("Email");
        txtEmail           = new javax.swing.JTextField();
        lblFechaNacimiento = new javax.swing.JLabel("Fecha Nac. (yyyy-MM-dd)");
        txtFechaNacimiento = new javax.swing.JTextField();
        lblTipoPaciente    = new javax.swing.JLabel("Tipo Paciente");
        cboTipoPaciente    = new javax.swing.JComboBox<>(new String[]{"PARTICULAR", "ASEGURADO", "CONVENIO"});

        btnAdicionar = new javax.swing.JButton("Adicionar");
        btnModificar = new javax.swing.JButton("Modificar");
        btnEliminar  = new javax.swing.JButton("Eliminar");
        btnBuscar    = new javax.swing.JButton("Buscar");
        btnCerrar    = new javax.swing.JButton("Cerrar");
        btnDarBaja   = new javax.swing.JButton("Dar de Baja");
        btnReactivar = new javax.swing.JButton("Reactivar");

        btnAdicionar.addActionListener(evt -> btnAdicionarActionPerformed(evt));
        btnModificar.addActionListener(evt -> btnModificarActionPerformed(evt));
        btnEliminar.addActionListener(evt -> btnEliminarActionPerformed(evt));
        btnBuscar.addActionListener(evt -> btnBuscarActionPerformed(evt));
        btnCerrar.addActionListener(evt -> btnCerrarActionPerformed(evt));
        btnDarBaja.addActionListener(evt -> btnDarBajaActionPerformed(evt));
        btnReactivar.addActionListener(evt -> btnReactivarActionPerformed(evt));

        javax.swing.JPanel panelForm = new javax.swing.JPanel(new java.awt.GridLayout(7, 2, 8, 8));
        panelForm.add(lblIdPaciente);      panelForm.add(txtIdPaciente);
        panelForm.add(lblNombre);          panelForm.add(txtNombre);
        panelForm.add(lblDireccion);       panelForm.add(txtDireccion);
        panelForm.add(lblTelefono);        panelForm.add(txtTelefono);
        panelForm.add(lblEmail);           panelForm.add(txtEmail);
        panelForm.add(lblFechaNacimiento); panelForm.add(txtFechaNacimiento);
        panelForm.add(lblTipoPaciente);    panelForm.add(cboTipoPaciente);

        javax.swing.JPanel panelBotones = new javax.swing.JPanel(new java.awt.FlowLayout());
        panelBotones.add(btnAdicionar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnDarBaja);
        panelBotones.add(btnReactivar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnCerrar);

        // ---- Panel de filtro por tipo ----
        lblFiltro     = new javax.swing.JLabel("Filtrar por Tipo:");
        cboFiltroTipo = new javax.swing.JComboBox<>(new String[]{"TODOS", "PARTICULAR", "ASEGURADO", "CONVENIO"});
        cboFiltroTipo.addActionListener(evt -> filtrar());

        // ---- Panel de filtro por estado ----
        lblFiltroEstado = new javax.swing.JLabel("Filtrar por Estado:");
        cboFiltroEstado = new javax.swing.JComboBox<>(new String[]{"TODOS", "ACTIVO", "INACTIVO"});
        cboFiltroEstado.addActionListener(evt -> filtrar());

        // ---- Panel de filtro por rango de fecha de alta ----
        lblFiltroFecha = new javax.swing.JLabel("Filtrar por Fecha de Alta:");
        lblDesde = new javax.swing.JLabel("Desde (yyyy-MM-dd HH:mm:ss)");
        txtDesde = new javax.swing.JTextField();
        lblHasta = new javax.swing.JLabel("Hasta (yyyy-MM-dd HH:mm:ss)");
        txtHasta = new javax.swing.JTextField();
        btnFiltrarFecha = new javax.swing.JButton("Filtrar por Fecha");
        btnLimpiarFiltroFecha = new javax.swing.JButton("Quitar Filtro Fecha");
        btnFiltrarFecha.addActionListener(evt -> btnFiltrarFechaActionPerformed(evt));
        btnLimpiarFiltroFecha.addActionListener(evt -> { txtDesde.setText(""); txtHasta.setText(""); filtrar(); });

        modeloTabla = new DefaultTableModel(
                new Object[]{"Codigo", "Nombre", "Tipo", "Estado", "Fecha Registro", "Fecha Baja"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tblResultados = new JTable(modeloTabla);

        lblTotal = new javax.swing.JLabel("Total: 0");

        javax.swing.JPanel panelFiltroTipo = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
        panelFiltroTipo.add(lblFiltro, java.awt.BorderLayout.WEST);
        panelFiltroTipo.add(cboFiltroTipo, java.awt.BorderLayout.CENTER);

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
        panelFiltroTop.add(panelFiltroTipo);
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

    // Consulta el DAO segun estado / tipo elegidos
    // Prioridad: si hay estado != TODOS se usa ese filtro, si no, filtra por tipo
    private void filtrar() {
        try {
            String estado = (String) cboFiltroEstado.getSelectedItem();
            String tipo = (String) cboFiltroTipo.getSelectedItem();
            List<PacienteTo> lista;

            if (estado != null && !estado.equals("TODOS")) {
                lista = pacienteDao.readByEstado(estado);
            } else if (tipo == null || tipo.equals("TODOS")) {
                lista = pacienteDao.readAll();
            } else {
                lista = pacienteDao.readByTipo(tipo);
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
            List<PacienteTo> lista = pacienteDao.readByFecha(desde, hasta);
            cargarTabla(lista);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al filtrar por fecha: " + ex.getMessage()
                    + "\nUse el formato yyyy-MM-dd HH:mm:ss");
        }
    }

    private void cargarTabla(List<PacienteTo> lista) {
        modeloTabla.setRowCount(0);
        for (PacienteTo p : lista) {
            modeloTabla.addRow(new Object[]{
                p.getIdpaciente(), p.getNombre(), p.getTipoPaciente(),
                p.getEstado(), p.getFechaRegistro(), p.getFechaBaja()
            });
        }
        lblTotal.setText("Total: " + lista.size());
    }

    private PacienteTo recogerDatos() {
        PacienteTo p = new PacienteTo();
        p.setIdpaciente(txtIdPaciente.getText().trim());
        p.setNombre(txtNombre.getText().trim());
        p.setDireccion(txtDireccion.getText().trim());
        p.setTelefono(txtTelefono.getText().trim());
        p.setEmail(txtEmail.getText().trim());
        p.setFechaNacimiento(txtFechaNacimiento.getText().trim());
        p.setTipoPaciente((String) cboTipoPaciente.getSelectedItem());
        return p;
    }

    private void limpiarCampos() {
        txtIdPaciente.setText("");
        txtNombre.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtFechaNacimiento.setText("");
        cboTipoPaciente.setSelectedIndex(0);
    }

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdPaciente.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Codigo y Nombre son obligatorios");
                return;
            }
            pacienteDao.create(recogerDatos());
            JOptionPane.showMessageDialog(this, "Paciente registrado correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al adicionar: " + ex.getMessage());
        }
    }

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdPaciente.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo del paciente a modificar");
                return;
            }
            pacienteDao.update(recogerDatos());
            JOptionPane.showMessageDialog(this, "Paciente modificado correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al modificar: " + ex.getMessage());
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdPaciente.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo del paciente a eliminar");
                return;
            }
            int resp = JOptionPane.showConfirmDialog(this,
                    "Esto elimina el registro FISICAMENTE de la base de datos.\n"
                    + "Si el paciente ya no atiende la clinica pero quieres conservar su historial,\n"
                    + "usa el boton 'Dar de Baja' en su lugar.\n\n"
                    + "Esta seguro de eliminar este paciente?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                pacienteDao.delete(recogerDatos());
                JOptionPane.showMessageDialog(this, "Paciente eliminado correctamente");
                limpiarCampos();
                filtrar();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
        }
    }

    // Baja logica: el paciente ya no atiende la clinica, se conserva su historial
    private void btnDarBajaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdPaciente.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo del paciente a dar de baja");
                return;
            }
            int resp = JOptionPane.showConfirmDialog(this, "Marcar este paciente como INACTIVO?",
                    "Confirmar baja", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                pacienteDao.darBaja(codigo);
                JOptionPane.showMessageDialog(this, "Paciente dado de baja correctamente");
                limpiarCampos();
                filtrar();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al dar de baja: " + ex.getMessage());
        }
    }

    // Reactivar: el paciente vuelve a atenderse en la clinica
    private void btnReactivarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdPaciente.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo del paciente a reactivar");
                return;
            }
            pacienteDao.reactivar(codigo);
            JOptionPane.showMessageDialog(this, "Paciente reactivado correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al reactivar: " + ex.getMessage());
        }
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdPaciente.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un codigo para buscar");
                return;
            }
            PacienteTo p = pacienteDao.find(codigo);
            if (p == null) {
                JOptionPane.showMessageDialog(this, "No se encontro el paciente con codigo " + codigo);
                return;
            }
            txtNombre.setText(p.getNombre());
            txtDireccion.setText(p.getDireccion());
            txtTelefono.setText(p.getTelefono());
            txtEmail.setText(p.getEmail());
            txtFechaNacimiento.setText(p.getFechaNacimiento());
            cboTipoPaciente.setSelectedItem(p.getTipoPaciente());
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
            java.util.logging.Logger.getLogger(PacienteManView.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new PacienteManView().setVisible(true);
        });
    }
}