package uni.formularios;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import uni.entity.MedicoTo;
import uni.entity.EspecialidadTo;
import uni.dao.MedicoDao;
import uni.dao.EspecialidadDao;

public class MedicoManView extends javax.swing.JFrame {

    private MedicoDao medicoDao = new MedicoDao();
    private EspecialidadDao especialidadDao = new EspecialidadDao();

    private javax.swing.JLabel lblIdMedico, lblNombre, lblDireccion, lblTelefono, lblEmail, lblCmp, lblEspecialidad;
    private javax.swing.JTextField txtIdMedico, txtNombre, txtDireccion, txtTelefono, txtEmail, txtCmp;
    private javax.swing.JComboBox<EspecialidadTo> cboEspecialidad;
    private javax.swing.JButton btnAdicionar, btnModificar, btnEliminar, btnBuscar, btnCerrar;
    private javax.swing.JButton btnDarBaja, btnReactivar;

    // Componentes del panel de filtro
    private javax.swing.JLabel lblFiltro, lblTotal;
    private javax.swing.JComboBox<String> cboFiltroEspecialidad;
    private List<EspecialidadTo> especialidadesFiltro; // paralelo a cboFiltroEspecialidad (index-1)
    private JTable tblResultados;
    private DefaultTableModel modeloTabla;

    // Filtro por estado: ACTIVO = en planilla, INACTIVO = despedido
    private javax.swing.JLabel lblFiltroEstado;
    private javax.swing.JComboBox<String> cboFiltroEstado;

    // Filtro por rango de fecha de registro (fecha de contratacion)
    private javax.swing.JLabel lblFiltroFecha, lblDesde, lblHasta;
    private javax.swing.JTextField txtDesde, txtHasta;
    private javax.swing.JButton btnFiltrarFecha, btnLimpiarFiltroFecha;

    public MedicoManView() {
        initComponents();
        cargarEspecialidades();
        filtrar();
    }

    private void initComponents() {
        setTitle("MANTENIMIENTO DE MEDICOS");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(true);
        setSize(1020, 420);

        lblIdMedico     = new javax.swing.JLabel("Codigo");
        txtIdMedico     = new javax.swing.JTextField();
        lblNombre       = new javax.swing.JLabel("Nombre");
        txtNombre       = new javax.swing.JTextField();
        lblDireccion    = new javax.swing.JLabel("Direccion");
        txtDireccion    = new javax.swing.JTextField();
        lblTelefono     = new javax.swing.JLabel("Telefono");
        txtTelefono     = new javax.swing.JTextField();
        lblEmail        = new javax.swing.JLabel("Email");
        txtEmail        = new javax.swing.JTextField();
        lblCmp          = new javax.swing.JLabel("CMP");
        txtCmp          = new javax.swing.JTextField();
        lblEspecialidad = new javax.swing.JLabel("Especialidad");
        cboEspecialidad = new javax.swing.JComboBox<>();

        btnAdicionar = new javax.swing.JButton("Adicionar");
        btnModificar = new javax.swing.JButton("Modificar");
        btnEliminar  = new javax.swing.JButton("Eliminar");
        btnBuscar    = new javax.swing.JButton("Buscar");
        btnCerrar    = new javax.swing.JButton("Cerrar");
        btnDarBaja   = new javax.swing.JButton("Despedir");
        btnReactivar = new javax.swing.JButton("Recontratar");

        btnAdicionar.addActionListener(evt -> btnAdicionarActionPerformed(evt));
        btnModificar.addActionListener(evt -> btnModificarActionPerformed(evt));
        btnEliminar.addActionListener(evt -> btnEliminarActionPerformed(evt));
        btnBuscar.addActionListener(evt -> btnBuscarActionPerformed(evt));
        btnCerrar.addActionListener(evt -> btnCerrarActionPerformed(evt));
        btnDarBaja.addActionListener(evt -> btnDarBajaActionPerformed(evt));
        btnReactivar.addActionListener(evt -> btnReactivarActionPerformed(evt));

        javax.swing.JPanel panelForm = new javax.swing.JPanel(new java.awt.GridLayout(7, 2, 8, 8));
        panelForm.add(lblIdMedico);     panelForm.add(txtIdMedico);
        panelForm.add(lblNombre);       panelForm.add(txtNombre);
        panelForm.add(lblDireccion);    panelForm.add(txtDireccion);
        panelForm.add(lblTelefono);     panelForm.add(txtTelefono);
        panelForm.add(lblEmail);        panelForm.add(txtEmail);
        panelForm.add(lblCmp);          panelForm.add(txtCmp);
        panelForm.add(lblEspecialidad); panelForm.add(cboEspecialidad);

        javax.swing.JPanel panelBotones = new javax.swing.JPanel(new java.awt.FlowLayout());
        panelBotones.add(btnAdicionar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnDarBaja);
        panelBotones.add(btnReactivar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnCerrar);

        // ---- Panel de filtro por especialidad ----
        lblFiltro             = new javax.swing.JLabel("Filtrar por Especialidad:");
        cboFiltroEspecialidad = new javax.swing.JComboBox<>();
        cboFiltroEspecialidad.addActionListener(evt -> filtrar());

        // ---- Panel de filtro por estado (despedido / activo) ----
        lblFiltroEstado = new javax.swing.JLabel("Filtrar por Estado:");
        cboFiltroEstado = new javax.swing.JComboBox<>(new String[]{"TODOS", "ACTIVO", "INACTIVO"});
        cboFiltroEstado.addActionListener(evt -> filtrar());

        // ---- Panel de filtro por rango de fecha de contratacion ----
        lblFiltroFecha = new javax.swing.JLabel("Filtrar por Fecha de Contratacion:");
        lblDesde = new javax.swing.JLabel("Desde (yyyy-MM-dd HH:mm:ss)");
        txtDesde = new javax.swing.JTextField();
        lblHasta = new javax.swing.JLabel("Hasta (yyyy-MM-dd HH:mm:ss)");
        txtHasta = new javax.swing.JTextField();
        btnFiltrarFecha = new javax.swing.JButton("Filtrar por Fecha");
        btnLimpiarFiltroFecha = new javax.swing.JButton("Quitar Filtro Fecha");
        btnFiltrarFecha.addActionListener(evt -> btnFiltrarFechaActionPerformed(evt));
        btnLimpiarFiltroFecha.addActionListener(evt -> { txtDesde.setText(""); txtHasta.setText(""); filtrar(); });

        modeloTabla = new DefaultTableModel(
                new Object[]{"Codigo", "Nombre", "CMP", "Especialidad", "Estado", "Fecha Registro", "Fecha Baja"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tblResultados = new JTable(modeloTabla);

        lblTotal = new javax.swing.JLabel("Total: 0");

        javax.swing.JPanel panelFiltroEspecialidad = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
        panelFiltroEspecialidad.add(lblFiltro, java.awt.BorderLayout.NORTH);
        panelFiltroEspecialidad.add(cboFiltroEspecialidad, java.awt.BorderLayout.SOUTH);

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
        panelFiltroTop.add(panelFiltroEspecialidad);
        panelFiltroTop.add(panelFiltroEstado);
        panelFiltroTop.add(panelFiltroFecha);
        panelFiltroTop.add(panelBotonesFecha);

        javax.swing.JPanel panelFiltro = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
        panelFiltro.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        panelFiltro.setPreferredSize(new java.awt.Dimension(400, 0));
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

    private void cargarEspecialidades() {
        try {
            List<EspecialidadTo> lista = especialidadDao.readAll();

            cboEspecialidad.removeAllItems();
            for (EspecialidadTo e : lista) {
                cboEspecialidad.addItem(e);
            }

            // Combo de filtro: primer item "TODOS", luego los nombres de especialidad
            especialidadesFiltro = lista;
            cboFiltroEspecialidad.removeAllItems();
            cboFiltroEspecialidad.addItem("TODOS");
            for (EspecialidadTo e : lista) {
                cboFiltroEspecialidad.addItem(e.getNombre());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar especialidades: " + ex.getMessage());
        }
    }

    // Consulta el DAO segun estado / especialidad elegidos en el combo de filtro
    // Prioridad: si hay estado != TODOS se usa ese filtro (activos/despedidos), si no, filtra por especialidad
    private void filtrar() {
        try {
            String estado = (String) cboFiltroEstado.getSelectedItem();
            int idx = cboFiltroEspecialidad.getSelectedIndex();
            List<MedicoTo> lista;

            if (estado != null && !estado.equals("TODOS")) {
                lista = medicoDao.readByEstado(estado);
            } else if (idx <= 0) { // TODOS o sin seleccion
                lista = medicoDao.readAll();
            } else {
                EspecialidadTo esp = especialidadesFiltro.get(idx - 1);
                lista = medicoDao.readByEspecialidad(esp.getIdespecialidad());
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
            List<MedicoTo> lista = medicoDao.readByFecha(desde, hasta);
            cargarTabla(lista);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al filtrar por fecha: " + ex.getMessage()
                    + "\nUse el formato yyyy-MM-dd HH:mm:ss");
        }
    }

    private void cargarTabla(List<MedicoTo> lista) {
        modeloTabla.setRowCount(0);
        for (MedicoTo m : lista) {
            String nombreEsp = m.getIdespecialidad();
            for (EspecialidadTo e : especialidadesFiltro) {
                if (e.getIdespecialidad().equals(m.getIdespecialidad())) {
                    nombreEsp = e.getNombre();
                    break;
                }
            }
            modeloTabla.addRow(new Object[]{
                m.getIdmedico(), m.getNombre(), m.getCmp(), nombreEsp,
                m.getEstado(), m.getFechaRegistro(), m.getFechaBaja()
            });
        }
        lblTotal.setText("Total: " + lista.size());
    }

    private MedicoTo recogerDatos() {
        MedicoTo m = new MedicoTo();
        m.setIdmedico(txtIdMedico.getText().trim());
        m.setNombre(txtNombre.getText().trim());
        m.setDireccion(txtDireccion.getText().trim());
        m.setTelefono(txtTelefono.getText().trim());
        m.setEmail(txtEmail.getText().trim());
        m.setCmp(txtCmp.getText().trim());
        EspecialidadTo esp = (EspecialidadTo) cboEspecialidad.getSelectedItem();
        if (esp != null) {
            m.setIdespecialidad(esp.getIdespecialidad());
        }
        return m;
    }

    private void limpiarCampos() {
        txtIdMedico.setText("");
        txtNombre.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtCmp.setText("");
        if (cboEspecialidad.getItemCount() > 0) cboEspecialidad.setSelectedIndex(0);
    }

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdMedico.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Codigo y Nombre son obligatorios");
                return;
            }
            medicoDao.create(recogerDatos());
            JOptionPane.showMessageDialog(this, "Medico registrado correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al adicionar: " + ex.getMessage());
        }
    }

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdMedico.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo del medico a modificar");
                return;
            }
            medicoDao.update(recogerDatos());
            JOptionPane.showMessageDialog(this, "Medico modificado correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al modificar: " + ex.getMessage());
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (txtIdMedico.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo del medico a eliminar");
                return;
            }
            int resp = JOptionPane.showConfirmDialog(this,
                    "Esto elimina el registro FISICAMENTE de la base de datos.\n"
                    + "Si el medico fue despedido pero quieres conservar su historial,\n"
                    + "usa el boton 'Despedir' en su lugar.\n\n"
                    + "Esta seguro de eliminar este medico?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                medicoDao.delete(recogerDatos());
                JOptionPane.showMessageDialog(this, "Medico eliminado correctamente");
                limpiarCampos();
                filtrar();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
        }
    }

    // Baja logica: el medico fue despedido, se conserva su historial
    private void btnDarBajaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdMedico.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo del medico a despedir");
                return;
            }
            int resp = JOptionPane.showConfirmDialog(this, "Marcar este medico como despedido (INACTIVO)?",
                    "Confirmar baja", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                medicoDao.darBaja(codigo);
                JOptionPane.showMessageDialog(this, "Medico despedido correctamente");
                limpiarCampos();
                filtrar();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al despedir: " + ex.getMessage());
        }
    }

    // Reactivar: el medico es recontratado
    private void btnReactivarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdMedico.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el codigo del medico a recontratar");
                return;
            }
            medicoDao.reactivar(codigo);
            JOptionPane.showMessageDialog(this, "Medico recontratado correctamente");
            limpiarCampos();
            filtrar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al recontratar: " + ex.getMessage());
        }
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = txtIdMedico.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un codigo para buscar");
                return;
            }
            MedicoTo m = medicoDao.find(codigo);
            if (m == null) {
                JOptionPane.showMessageDialog(this, "No se encontro el medico con codigo " + codigo);
                return;
            }
            txtNombre.setText(m.getNombre());
            txtDireccion.setText(m.getDireccion());
            txtTelefono.setText(m.getTelefono());
            txtEmail.setText(m.getEmail());
            txtCmp.setText(m.getCmp());
            for (int i = 0; i < cboEspecialidad.getItemCount(); i++) {
                EspecialidadTo e = cboEspecialidad.getItemAt(i);
                if (e.getIdespecialidad().equals(m.getIdespecialidad())) {
                    cboEspecialidad.setSelectedIndex(i);
                    break;
                }
            }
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
            java.util.logging.Logger.getLogger(MedicoManView.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new MedicoManView().setVisible(true);
        });
    }
}