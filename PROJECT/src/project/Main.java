/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;


public class Main extends FrontEnd {

    private JLabel titleLabel = new JLabel("Menu Principal");
    private JButton btnLogin = new JButton("Login");
    private JButton btnCerrar = new JButton("Cerrar");
    private String imagen = "/proyectocal/imagenes/FONDO1.jpg";

    public Main() {
        FrameConFondo(this, cargarFondo(imagen));
        titulo1(titleLabel);
        JButton[] botones = new JButton[]{btnLogin, btnCerrar};
        disBoton(botones);
        layoutBtn(botones);
        acciones();
    }

    public void acciones() {
        btnCerrar.addActionListener(e -> {
            this.dispose();
        });

        btnLogin.addActionListener(e -> {
            if (Usuarios.validarUserVisual()) {
                this.dispose();
                MenuFrame lFrame = new MenuFrame();
                lFrame.setVisible(true); 
            }
        });
    }

    public static void main(String[] args) {
        Usuarios.users.add(new LogicaUsuario("admin", "Said", "admin", "supersecreto", 18));
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}