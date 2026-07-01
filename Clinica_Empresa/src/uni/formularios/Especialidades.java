package uni.formularios;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import uni.entity.EspecialidadTo;
import uni.dao.EspecialidadDao;

public class Especialidades extends javax.swing.JFrame {

    private EspecialidadDao especialidadDao = new EspecialidadDao();

    private javax.swing.JLabel lblIdEspecialidad, lblNombre, lblDescripcion, lblArea;
    private javax.swing.JTextField txtIdEspecialidad, txtNombre;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JComboBox<String> cboArea;
    private javax.swing.JButton btnAdicionar, btnModificar, btnEliminar, btnBuscar, btnCerrar;
    private javax.swing.JButton btnDarBaja, btnReactivar;

    // Componentes del panel de filtro
    private javax.swing.JLabel lblFiltro, lblTotal;
    private javax.swing.JComboBox<String> cboFiltroArea;
    private JTable tblResultados;
    private DefaultTableModel modeloTabla;

    // Filtro por estado (ACTIVO/INACTIVO)
    private javax.swing.JLabel lblFiltroEstado;
    private javax.swing.JComboBox<String> cboFiltroEstado;

    // Filtro por rango de fecha de registro
    private javax.swing.JLabel lblFiltroFecha, lblDesde, lblHasta;
    private javax.swing.JTextField txtDesde, txtHasta;
    private javax.swing.JButton btnFiltrarFecha, btnLimpiarFiltroFecha;

    public Especialidades() {
        initComponents();
        filtrar();
    }

    private void initComponents() {
        setTitle("MANTENIMIENTO DE ESPECIALIDADES");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(true);
        setSize(980, 420);

        lblIdEspecialidad = new javax.swing.JLabel("Codigo");
        txtIdEspecialidad = new javax.swing.JTextField();
        lblNombre         = new javax.swing.JLabel("Nombre");
        txtNombre         = new javax.swing.JTextField();
        lblDescripcion    = new javax.swing.JLabel("Descripcion");
        txtDescripcion    = new javax.swing.JTextArea(3, 20);
        lblArea           = new javax.swing.JLabel("Area");
        cboArea           = new javax.swing.JComboBox<>(new String[]{"CLINICA", "QUIRURGICA", "DIAGNOSTICO"});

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

        javax.swing.JPanel panelForm = new javax.swing.JPanel(new java.awt.GridLayout(4, 2, 8, 8));
        panelForm.add(lblIdEspecialidad); panelForm.add(txtIdEspecialidad);
        panelForm.add(lblNombre);         panelForm.add(txtNombre);
        panelForm.add(lblDescripcion);    panelForm.add(new javax.swing.JScrollPane(txtDescripcion));
        panelForm.add(lblArea);           panelForm.add(cboArea);

        javax.swing.JPanel panelBotones = new javax.swing.JPanel(new java.awt.FlowLayout());
        panelBotones.add(btnAdicionar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnDarBaja);
        panelBotones.add(btnReactivar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnCerrar);

        // ---- Panel de filtro por area ----
        lblFiltro     = new javax.swing.JLabel("Filtrar por Area:");
        cboFiltroArea = new javax.swing.JComboBox<>(new String[]{"TODOS", "CLINICA", "QUIRURGICA", "DIAGNOSTICO"});
        cboFiltroArea.addActionListener(evt -> filtrar());

        // ---- Panel de filtro por estado ----
        lblFiltroEstado = new javax.swing.JLabel("Filtrar por Estado:");
        cboFiltroEstado = new javax.swing.JComboBox<>(new String[]{"TODOS", "ACTIVO", "INACTIVO"});
        cboFiltroEstado.addActionListener(evt -> filtrar());

        // ---- Panel de filtro por fecha de registro ----
        lblFiltroFecha = new javax.swing.JLabel("Filtrar por Fecha de Registro:");
        lblDesde = new javax.swing.JLabel("Desde (yyyy-MM-dd HH:mm:ss)");
        txtDesde = new javax.swing.JTextField();
        lblHasta = new javax.swing.JLabel("Hasta (yyyy-MM-dd HH:mm:ss)");
        txtHasta = new javax.swing.JTextField();
        btnFiltrarFecha = new javax.swing.JButton("Filtrar por Fecha");
        btnLimpiarFiltroFecha = new javax.swing.JButton("Quitar Filtro Fecha");
        btnFiltrarFecha.addActionListener(evt -> btnFiltrarFechaActionPerformed(evt));
        btnLimpiarFiltroFecha.addActionListener(evt -> { txtDesde.setText(""); txtHasta.setText(""); filtrar(); });

        modeloTabla = new DefaultTableModel(
                new Object[]{"Codigo", "Nombre", "Area", "Estado", "Fecha Registro", "Fecha Baja"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tblResultados = new JTable(modeloTabla);

        lblTotal = new javax.swing.JLabel("Total: 0");

        javax.swing.JPanel panelFiltroArea = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
        panelFiltroArea.add(lblFiltro, java.awt.BorderLayout.WEST);
        panelFiltroArea.add(cboFiltroArea, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel panelFiltroEstado = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
        panelFiltroEstado.add(lblFiltroEstado, java.awt.BorderLayout.WEST);
        panelFiltroEstado.add(cboFiltroEstado, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel panelFiltroFecha = new javax.swing.JPanel(new java.awt.GridLayout(5, 1, 3, 3));
        panelFiltroFecha.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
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
        panelFiltroTop.add(panelFiltroArea);
        panelFiltroTop.add(panelFiltroEstado);
        panelFiltroTop.add(panelFiltroFecha);
        panelFiltroTop.add(panelBotonesFecha);

        javax.swing.JPanel panelFiltro = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
        panelFiltro.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        panelFiltro.setPreferredSize(new java.awt.Dimension(360, 0));
        panelFiltro.add(panelFiltroTop, java.awt.BorderLayout.NORTH);
        panelFiltro.add(new javax.swing.JScrollPane(tblResultados), java.awt.BorderLayout.CENTER);
        panelFiltro.add(lblTotal, java.awt.BorderLayout.SOUTH);

        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));
        getContentPane().add(panelForm, java.awt.BorderLayout.CENTER);
        getContentPane().add(panelBotones, java.awt.BorderLayout.SOUTH);
        getContentPane().add(panelFiltro, java.awt.BorderLayout.EAST);

        pack();
        setSize(980, 420);
    }

    // Consulta el DAO segun el area/estado elegido y refresca la tabla
    // Prioridad: si hay estado != TODOS se usa ese filtro, si no, filtra por area
    private void filtrar() {
        try {
            String estado = (String) cboFiltroEstado.getSelectedItem();
            String area = (String) cboFiltroArea.getSelectedItem();
            List<EspecialidadTo> lista;

            if (estado != null && !estado.equals("TODOS")) {
                lista = especialidadDao.readByEstado(estado);
            } else if (area == null || area.equals("TODOS")) {
                lista = especialidadDao.readAll();
            } else {
                lista = especialidadDao.readByArea(area);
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
            List<EspecialidadTo> lista = especialidadDao.readByFecha(desde, hasta);
            cargarTabla(lista);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al filtrar por fecha: " + ex.getMessage()
                    + "\nUse el formato yyyy-MM-dd HH:mm:ss");
        }
    }

    private void cargarTabla(List<EspecialidadTo> lista) {
        modeloTabla.setRowCount(0);
        for (EspecialidadTo e : lista) {
            modeloTabla.addRow(new Object[]{
                e.getIdespecialidad(), e.getNombre(), e.getArea(),
                e.getEstado(), e.getFechaRegistro(), e.getFechaBaja()
            });
        }
        lblTotal.setText("Total: " + lista.size());
    }

    private EspecialidadTo recogerDatos() {
        EspecialidadTo e = new EspecialidadTo();
        e.setIdespecialidad(txtIdEspecialidad.getText().trim());
        e.setNombre(txtNombre.getText().trim());
        e.setDescripcion(txtDescripcion.getText().trim());
        e.setArea((String) cboArea.getSelectedItem());
        return e;
    }

    private void limpiarCampos() {
        txtIdEspecialidad.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        cboArea.setSelectedIndex(0);
    }

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdEspecialidad.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Codigo y Nombre son obligatorios");
                return;
            }
            especialidadDao.create(recogerDatos());
            JOptionPane.showMessageDialog(this, "Especialidad registrada correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al adicionar: " + ex.getMessage());
        }
    }

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdEspecialidad.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo de la especialidad a modificar");
                return;
            }
            especialidadDao.update(recogerDatos());
            JOptionPane.showMessageDialog(this, "Especialidad modificada correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al modificar: " + ex.getMessage());
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdEspecialidad.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo de la especialidad a eliminar");
                return;
            }
            int resp = JOptionPane.showConfirmDialog(this,
                    "Esto elimina el registro FISICAMENTE de la base de datos.\n"
                    + "Si la especialidad ya no se ofrece pero quieres conservar el historial,\n"
                    + "usa el boton 'Dar de Baja' en su lugar.\n\n"
                    + "Esta seguro de eliminar esta especialidad?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                especialidadDao.delete(recogerDatos());
                JOptionPane.showMessageDialog(this, "Especialidad eliminada correctamente");
                limpiarCampos();
                filtrar();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
        }
    }

    // Baja logica: la especialidad deja de ofrecerse pero se conserva el historial
    private void btnDarBajaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdEspecialidad.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo de la especialidad a dar de baja");
                return;
            }
            int resp = JOptionPane.showConfirmDialog(this, "Marcar esta especialidad como INACTIVO?",
                    "Confirmar baja", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                especialidadDao.darBaja(codigo);
                JOptionPane.showMessageDialog(this, "Especialidad dada de baja correctamente");
                limpiarCampos();
                filtrar();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al dar de baja: " + ex.getMessage());
        }
    }

    // Reactivar: la especialidad se vuelve a ofrecer
    private void btnReactivarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdEspecialidad.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo de la especialidad a reactivar");
                return;
            }
            especialidadDao.reactivar(codigo);
            JOptionPane.showMessageDialog(this, "Especialidad reactivada correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al reactivar: " + ex.getMessage());
        }
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdEspecialidad.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un codigo para buscar");
                return;
            }
            EspecialidadTo e = especialidadDao.find(codigo);
            if (e == null) {
                JOptionPane.showMessageDialog(this, "No se encontro la especialidad con codigo " + codigo);
                return;
            }
            txtNombre.setText(e.getNombre());
            txtDescripcion.setText(e.getDescripcion());
            cboArea.setSelectedItem(e.getArea());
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
            java.util.logging.Logger.getLogger(Especialidades.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new Especialidades().setVisible(true);
        });
    }
}