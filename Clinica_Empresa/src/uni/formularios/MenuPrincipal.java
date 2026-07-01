package uni.formularios;

import javax.swing.JOptionPane;

public class MenuPrincipal extends javax.swing.JFrame {

    private javax.swing.JButton btnEspecialidades, btnMedicos, btnPacientes, btnSedes, btnSalir;
    private javax.swing.JLabel lblTitulo;

    public MenuPrincipal() {
        initComponents();
    }

    private void initComponents() {
        setTitle("SISTEMA CLINICO - MENU PRINCIPAL");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(350, 320);
        setLocationRelativeTo(null);

        lblTitulo = new javax.swing.JLabel("OPCIONES", javax.swing.SwingConstants.CENTER);
        lblTitulo.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 16));

        btnEspecialidades = new javax.swing.JButton("Especialidades");
        btnMedicos        = new javax.swing.JButton("Medicos");
        btnPacientes      = new javax.swing.JButton("Pacientes");
        btnSedes          = new javax.swing.JButton("Sedes");
        btnSalir          = new javax.swing.JButton("Salir");

        java.awt.Dimension tamBoton = new java.awt.Dimension(200, 40);
        btnEspecialidades.setPreferredSize(tamBoton);
        btnMedicos.setPreferredSize(tamBoton);
        btnPacientes.setPreferredSize(tamBoton);
        btnSedes.setPreferredSize(tamBoton);
        btnSalir.setPreferredSize(tamBoton);

        btnEspecialidades.addActionListener(evt -> btnEspecialidadesActionPerformed(evt));
        btnMedicos.addActionListener(evt -> btnMedicosActionPerformed(evt));
        btnPacientes.addActionListener(evt -> btnPacientesActionPerformed(evt));
        btnSedes.addActionListener(evt -> btnSedesActionPerformed(evt));
        btnSalir.addActionListener(evt -> btnSalirActionPerformed(evt));

        javax.swing.JPanel panelBotones = new javax.swing.JPanel();
        panelBotones.setLayout(new javax.swing.BoxLayout(panelBotones, javax.swing.BoxLayout.Y_AXIS));
        panelBotones.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 20, 15, 20));

        panelBotones.add(centrar(btnEspecialidades));
        panelBotones.add(javax.swing.Box.createVerticalStrut(10));
        panelBotones.add(centrar(btnMedicos));
        panelBotones.add(javax.swing.Box.createVerticalStrut(10));
        panelBotones.add(centrar(btnPacientes));
        panelBotones.add(javax.swing.Box.createVerticalStrut(10));
        panelBotones.add(centrar(btnSedes));
        panelBotones.add(javax.swing.Box.createVerticalStrut(20));
        panelBotones.add(centrar(btnSalir));

        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));
        getContentPane().add(lblTitulo, java.awt.BorderLayout.NORTH);
        getContentPane().add(panelBotones, java.awt.BorderLayout.CENTER);

        pack();
        setSize(350, 320);
    }

    // Centra un boton dentro del BoxLayout vertical
    private javax.swing.JPanel centrar(javax.swing.JButton boton) {
        javax.swing.JPanel p = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 0));
        p.add(boton);
        return p;
    }

    private void btnEspecialidadesActionPerformed(java.awt.event.ActionEvent evt) {
        new Especialidades().setVisible(true);
    }

    private void btnMedicosActionPerformed(java.awt.event.ActionEvent evt) {
        new MedicoManView().setVisible(true);
    }

    private void btnPacientesActionPerformed(java.awt.event.ActionEvent evt) {
        new PacienteManView().setVisible(true);
    }

    private void btnSedesActionPerformed(java.awt.event.ActionEvent evt) {
        new SedeManView().setVisible(true);
    }

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {
        int resp = JOptionPane.showConfirmDialog(this, "Desea salir del sistema?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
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
            java.util.logging.Logger.getLogger(MenuPrincipal.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new MenuPrincipal().setVisible(true);
        });
    }
}