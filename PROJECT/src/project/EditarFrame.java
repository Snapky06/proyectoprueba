/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author saidn
 */
public class EditarFrame extends FrontEnd {

    private String imagen = "/proyectocal/imagenes/FONDO1.jpg";
    private JOptionPane tipo = new JOptionPane("tipo");
    private JTextField  nom = new JTextField("Nombre Completo");
    private JTextField  us = new JTextField("Username");
    private JTextField  pass = new JTextField("Password");
    private JTextField  edad = new JTextField("Edad");
    private JLabel tit = new JLabel("Editar Usuario");

    public EditarFrame() {

        FrameConFondo(this, cargarFondo(imagen));
        titulo1(tit);

    }

}
