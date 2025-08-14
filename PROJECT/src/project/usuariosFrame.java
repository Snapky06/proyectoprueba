/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import javax.swing.JButton;
import javax.swing.JLabel;

public class usuariosFrame extends FrontEnd {

    private JButton btnCrear = new JButton("Crear Usuarios");
    private JButton btnEditar = new JButton("Editar Usuario");
    private JButton btnBorrar = new JButton("Borrar Usuario");
    private JButton btnRegresar = new JButton("Regresar");
    private String imagen = "/proyectocal/imagenes/FONDO1.jpg";
    private JLabel tit = new JLabel("Usuarios");

    public usuariosFrame() {
        FrameConFondo(this, cargarFondo(imagen));
        titulo1(tit);
        JButton[] botones = new JButton[]{btnCrear, btnEditar, btnBorrar, btnRegresar};
        disBoton(botones);
        layoutBtn(botones);
        acciones();
    }

    public void acciones() {
        btnEditar.addActionListener(e -> {
            if (Usuarios.validarUserVisual()) {
                this.dispose();
                EditarFrame editar = new EditarFrame();
                editar.setVisible(true);
            }
        });
        
        btnCrear.addActionListener(e -> {
            if (Usuarios.validarUserVisual()) {
                this.dispose();
                crearUsuarioFrame crear = new crearUsuarioFrame();
                crear.setVisible(true);
            }
        });

        btnRegresar.addActionListener(e -> {
            this.dispose();
            MenuFrame menu = new MenuFrame();
            menu.setVisible(true);
        });
    }
}