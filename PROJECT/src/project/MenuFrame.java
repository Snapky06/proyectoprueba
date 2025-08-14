/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/**
 *
 * @author saidn
 * * CORRECCIONES:
 * 1.  Se eliminó la variable de instancia `usuarios` que no se utilizaba.
 * 2.  Se eliminó la línea que agregaba el usuario "admin". Esta lógica se movió
 * al punto de entrada de la aplicación (`Main.java`) para asegurar que el usuario
 * exista antes de que se muestre la pantalla de login.
 */
public class MenuFrame extends FrontEnd {
    private JButton btnAdministracion = new JButton("Eventos");
    private JButton btnUsuarios = new JButton("Usuarios");
    private JButton btnReportes = new JButton("Reportes");
    private JButton btnRegresar = new JButton("Salir");
    private JLabel tit = new JLabel("Menu");
    private String imagen = "/proyectocal/imagenes/FONDO1.jpg";
    
    public MenuFrame(){
        FrameConFondo(this, cargarFondo(imagen));
        titulo1(tit);
        JButton[] botones = new JButton[]{btnAdministracion, btnUsuarios,btnReportes,btnRegresar};
        disBoton(botones);
        layoutBtn(botones);
        acciones();
    }
    
    public void acciones(){
        btnUsuarios.addActionListener(e ->{
            this.dispose();
            usuariosFrame usF = new usuariosFrame();
            usF.setVisible(true);
        });
    
        btnRegresar.addActionListener(e -> {
            this.dispose();
            // Lanza la ventana principal de nuevo al salir del menú
            Main mainFrame = new Main();
            mainFrame.setVisible(true);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuFrame().setVisible(true));
    }
}
