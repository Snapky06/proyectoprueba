/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Usuarios {

    public static ArrayList<LogicaUsuario> users = new ArrayList<>();

    public static boolean validarUserVisual() {
        JTextField userField = new JTextField(14);
        JPasswordField passField = new JPasswordField(14);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Usuario:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(userField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Contrasena:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(passField, gbc);

        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Login",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return false;
        }

        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (user.trim().isEmpty() || pass.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Usuario o Contrasena Vacios");
            return false;
        }

        for (LogicaUsuario e : users) {
            if (e.user.equals(user)) {
                if (e.pass.equals(pass)) {
                    JOptionPane.showMessageDialog(null, "Usuario Encontrado Correctamente");
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, "La Contrasena Es Erronea");
                    return false;
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Usuario No Encontrado");
        return false;
    }

    public static int indiceUsuarios(String user, String pass) {
        for (int i = 0; i < users.size(); i++) {
            LogicaUsuario u = users.get(i);
            if (u.user.equals(user) && u.pass.equals(pass)) {
                JOptionPane.showMessageDialog(null, "Usuario Encontrado Correctamente");
                return i; 
            }
        }
        JOptionPane.showMessageDialog(null, "Usuario No Encontrado");
        return -1;
    }

    public static void editarUsuario(String tipo, String nombre, String user, String pass, int edad) {
        int i = indiceUsuarios(user, pass);
        if (i != -1) { 
            users.set(i, new LogicaUsuario(tipo, nombre, user, pass, edad));
        }
    }

    public static void eliminarUsuario(String user, String pass) {
        int i = indiceUsuarios(user, pass);
        if (i != -1) { 
            users.remove(i);
        }
    }

    public static void addUser(String tipo, String nombre, String user, String pass, int edad) {
for (LogicaUsuario e : users) {
            if (e.user.equals(user)) {
                JOptionPane.showMessageDialog(null, "Este Usuario Ya Esta En Existencia");
                return; 
            }
        }

        if (pass.matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$")) {
            users.add(new LogicaUsuario(tipo, nombre, user, pass, edad));
            JOptionPane.showMessageDialog(null, "Se Anadio Correctamente El Nuevo Usuario");
        } else {
            JOptionPane.showMessageDialog(null, "La Contrasena Debe Contener Minimo 8 Caracteres, una letra, un numero y un caracter especial.");
        }
        
    }
    
    public static boolean ValidacionTipo(){
    
    }
}
