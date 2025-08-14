/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

/**
 *
 * @author saidn
 */
public class FrontEnd extends JFrame {

    private static final Color PASTEL_AZUL = new Color(168, 205, 224);
    private static final Color TEXTO_OSCURO = new Color(46, 58, 70);

    public FrontEnd() {

    }

    public void FrameConFondo(JFrame frame, Image bg) {
        frame.setSize(1000, 800);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel bgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (bg != null) {
                    g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        frame.setContentPane(bgPanel);
        frame.getContentPane().setLayout(new GridBagLayout());
    }

    public Image cargarFondo(String imagen) {
        try {
            return ImageIO.read(
                    FrontEnd.class.getResource(imagen)
            );
        } catch (IOException | IllegalArgumentException ex) {
            System.err.println("No pude cargar el fondo: " + ex.getMessage());
            return null;
        }

    }

    public void titulo1(JLabel titleLabel) {
        titleLabel.setFont(new Font("Arial", Font.BOLD, 60));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(PASTEL_AZUL);
        titleLabel.setForeground(TEXTO_OSCURO);
        titleLabel.setBorder(BorderFactory.createLineBorder(TEXTO_OSCURO, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 5, 50, 5);
        gbc.fill = GridBagConstraints.NORTH;
        getContentPane().add(titleLabel, gbc);
    }

    public void disBoton(JButton btn[]) {
        Font buttonFont = new Font("Arial", Font.BOLD, 32);
        Dimension buttonSize = new Dimension(200, 70);

        int length = btn.length;
        for (int i = 0; i < length; i++) {
            btn[i].setFont(buttonFont);
            btn[i].setPreferredSize(buttonSize);
            btn[i].setOpaque(true);
            btn[i].setContentAreaFilled(true);
            btn[i].setBorderPainted(true);
            btn[i].setBackground(PASTEL_AZUL);
            btn[i].setForeground(TEXTO_OSCURO);
            btn[i].setBorder(BorderFactory.createLineBorder(TEXTO_OSCURO, 10));
        }

    }

    public void layoutBtn(JButton btn[]) {
        JPanel panel = new JPanel(new GridLayout(3, 1, 0, 50));
        if (btn.length == 4) {
            panel = new JPanel(new GridLayout(2, 2, 30, 70));
        }
        panel.setOpaque(false);
        disBoton(btn);
        for (int i = 0; i < btn.length; i++) {
            panel.add(btn[i]);
        }

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(30, 0, 1, 0);
        if (btn.length == 4) {
            
            gbc.insets = new Insets(30, 0, 200, 0);
        }
        getContentPane().add(panel, gbc);
    }

    public void camposLogin(JTextField campoUsuario, JTextField campoContrasena) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);

        Font textFont = new Font("Arial", Font.PLAIN, 28);

        campoUsuario.setFont(textFont);
        campoUsuario.setBackground(PASTEL_AZUL);
        campoUsuario.setForeground(TEXTO_OSCURO);
        campoUsuario.setBorder(BorderFactory.createLineBorder(TEXTO_OSCURO, 4));
        campoUsuario.setColumns(15);

        campoContrasena.setFont(textFont);
        campoContrasena.setBackground(PASTEL_AZUL);
        campoContrasena.setForeground(TEXTO_OSCURO);
        campoContrasena.setBorder(BorderFactory.createLineBorder(TEXTO_OSCURO, 4));
        campoContrasena.setColumns(15);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(new Font("Arial", Font.BOLD, 24));
        lblUsuario.setForeground(TEXTO_OSCURO);
        lblUsuario.setBackground(PASTEL_AZUL);
        lblUsuario.setBorder(BorderFactory.createLineBorder(TEXTO_OSCURO, 4));

        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(new Font("Arial", Font.BOLD, 24));
        lblContrasena.setForeground(TEXTO_OSCURO);
        lblContrasena.setBackground(PASTEL_AZUL);
        lblContrasena.setBorder(BorderFactory.createLineBorder(TEXTO_OSCURO, 4));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(30, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblUsuario, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(campoUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(lblContrasena, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(campoContrasena, gbc);

        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.gridx = 0;
        gbcMain.gridy = 2;
        gbcMain.anchor = GridBagConstraints.CENTER;
        gbcMain.insets = new Insets(30, 0, 20, 0);

        getContentPane().add(panel, gbcMain);
    }

    public void botonesAbajo(JButton[] btn) {
        JPanel panel = new JPanel(new GridLayout(1, 2, 50, 0));
        panel.setOpaque(false);

        disBoton(btn);

        for (JButton b : btn) {
            panel.add(b);
        }

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.SOUTH;
        gbc.insets = new Insets(50, 0, 30, 0);

        getContentPane().add(panel, gbc);
    }

public void AgregarVisual(JOptionPane Tipo,
                          JTextField NombreCompleto,
                          JTextField User,
                          JTextField Pass,
                          JTextField Edad) {
    AgregarVisual(Tipo, new JTextField[]{NombreCompleto, User, Pass, Edad});
}


public void AgregarVisual(JOptionPane Tipo, JTextField[] campos) {
    if (campos == null || campos.length < 4) {
        throw new IllegalArgumentException("Se esperan 4 JTextField: NombreCompleto, User, Pass, Edad.");
    }
    final JTextField nombre = campos[0];
    final JTextField user   = campos[1];
    final JTextField pass   = campos[2];
    final JTextField edad   = campos[3];

    // Guardar UI actual para restaurar
    java.util.Map<Object,Object> old = new java.util.HashMap<>();
    Object[] keys = {
        "OptionPane.background","Panel.background",
        "OptionPane.messageForeground","OptionPane.messageFont",
        "OptionPane.buttonFont"
    };
    for (Object k : keys) old.put(k, javax.swing.UIManager.get(k));

    try {
        // Toque de estilo sencillo y consistente
        javax.swing.UIManager.put("OptionPane.background", PASTEL_AZUL);
        javax.swing.UIManager.put("Panel.background", PASTEL_AZUL);
        javax.swing.UIManager.put("OptionPane.messageForeground", TEXTO_OSCURO);
        javax.swing.UIManager.put("OptionPane.messageFont", new Font("Arial", Font.PLAIN, 20));
        javax.swing.UIManager.put("OptionPane.buttonFont", new Font("Arial", Font.BOLD, 18));

        // Panel del formulario
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(true);
        form.setBackground(PASTEL_AZUL);

        // Estilo de campos
        Font fontCampo = new Font("Arial", Font.PLAIN, 26);
        for (JTextField f : new JTextField[]{nombre, user, pass, edad}) {
            f.setFont(fontCampo);
            f.setBackground(Color.WHITE);
            f.setForeground(TEXTO_OSCURO);
            f.setBorder(BorderFactory.createLineBorder(TEXTO_OSCURO, 3));
            f.setColumns(16);
        }

        // Etiquetas compactas
        String[] titulos = { "Nombre completo:", "Usuario:", "Contraseña:", "Edad:", "Tipo:" };
        JLabel[] labels = new JLabel[titulos.length];
        for (int i = 0; i < titulos.length; i++) {
            labels[i] = new JLabel(titulos[i]);
            labels[i].setFont(new Font("Arial", Font.BOLD, 22));
            labels[i].setForeground(TEXTO_OSCURO);
            labels[i].setOpaque(true);
            labels[i].setBackground(PASTEL_AZUL);
            labels[i].setBorder(BorderFactory.createLineBorder(TEXTO_OSCURO, 3));
        }

        // Opciones de Tipo (3)
        JRadioButton rbLimitado    = new JRadioButton("Limitado", true);
        JRadioButton rbAdmin       = new JRadioButton("Administrador");
        JRadioButton rbContenidos  = new JRadioButton("Contenidos");
        ButtonGroup grupo = new ButtonGroup();
        for (JRadioButton rb : new JRadioButton[]{rbLimitado, rbAdmin, rbContenidos}) {
            rb.setOpaque(false);
            rb.setFont(new Font("Arial", Font.PLAIN, 20));
            rb.setForeground(TEXTO_OSCURO);
            grupo.add(rb);
        }
        JPanel panelTipo = new JPanel(new GridBagLayout());
        panelTipo.setOpaque(false);
        GridBagConstraints gt = new GridBagConstraints();
        gt.insets = new Insets(5, 5, 5, 5);
        gt.gridx = 0; gt.gridy = 0; panelTipo.add(rbLimitado, gt);
        gt.gridx = 1; gt.gridy = 0; panelTipo.add(rbAdmin, gt);
        gt.gridx = 2; gt.gridy = 0; panelTipo.add(rbContenidos, gt);

        // Colocación simple con GridBag
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 8, 12);
        gbc.anchor = GridBagConstraints.WEST;

        // Fila 0: Nombre
        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE;
        form.add(labels[0], gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(nombre, gbc);

        // Fila 1: Usuario
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        form.add(labels[1], gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(user, gbc);

        // Fila 2: Contraseña
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        form.add(labels[2], gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(pass, gbc);

        // Fila 3: Edad
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        form.add(labels[3], gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(edad, gbc);

        // Fila 4: Tipo
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        form.add(labels[4], gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(panelTipo, gbc);

        // Mostrar diálogo
        int resp = JOptionPane.showConfirmDialog(
                this, form, "Nuevo usuario",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        // Guarda el tipo como clientProperty en el campo 'User' (fácil de recuperar luego)
        if (resp == JOptionPane.OK_OPTION) {
            String tipoSel = rbAdmin.isSelected() ? "Administrador"
                           : rbContenidos.isSelected() ? "Contenidos"
                           : "Limitado";
            user.putClientProperty("tipo", tipoSel);
        } else {
            user.putClientProperty("tipo", null);
        }

    } finally {
        // Restaurar UI defaults
        for (var e : old.entrySet()) javax.swing.UIManager.put(e.getKey(), e.getValue());
    }
}




}
