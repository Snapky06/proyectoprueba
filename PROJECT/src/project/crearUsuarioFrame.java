package project;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class crearUsuarioFrame extends FrontEnd {

    private final JButton btnRegresar = new JButton("Regresar");
    private final JButton btnCrear    = new JButton("Crear");
    private final String imagen       = "/proyectocal/imagenes/FONDO1.jpg";
    private final JLabel tit          = new JLabel("Usuarios");

    // Si quieres mantener un JOptionPane como campo, renómbralo para no confundir con la variable 'tipo' del listener.
    private final JOptionPane tipoPane = new JOptionPane("tipo");

    // Campos que usará el JOptionPane “bonito”
    private final JTextField tfNombre = new JTextField("Nombre Completo");
    private final JTextField tfUser   = new JTextField("Username");
    private final JTextField tfPass   = new JTextField("Password");
    private final JTextField tfEdad   = new JTextField("Edad");

    public crearUsuarioFrame() {
        FrameConFondo(this, cargarFondo(imagen));
        titulo1(tit);

        JButton[] botones = new JButton[]{btnCrear, btnRegresar};
        disBoton(botones);
        layoutBtn(botones);
        botonesAbajo(botones);

        acciones();
    }

    public void acciones() {
        btnCrear.addActionListener(e -> {
            // Muestra el JOptionPane bonito y deja los campos con lo ingresado si confirman
            AgregarVisual(null, new JTextField[]{tfNombre, tfUser, tfPass, tfEdad});

            // Si cancelaron, no habrá 'tipo'
            String tipo = (String) tfUser.getClientProperty("tipo");
            if (tipo == null) return;

            // Toma de datos
            String nombre = tfNombre.getText().trim();
            String user   = tfUser.getText().trim();
            String pass   = tfPass.getText().trim();
            String edadTx = tfEdad.getText().trim();

            // Validaciones mínimas
            if (nombre.isEmpty() || user.isEmpty() || pass.isEmpty() || edadTx.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Completa todos los campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int edad;
            try {
                edad = Integer.parseInt(edadTx);
                if (edad < 0 || edad > 120) {
                    JOptionPane.showMessageDialog(this, "Edad inválida (0–120).", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (NumberFormatException exx) {
                JOptionPane.showMessageDialog(this, "La edad debe ser un número entero.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Alta usando tu función existente (valida duplicados y contraseña)
            Usuarios.addUser(tipo, nombre, user, pass, edad);

            // Limpieza de campos
            tfNombre.setText("");
            tfUser.setText("");
            tfPass.setText("");
            tfEdad.setText("");
            tfUser.putClientProperty("tipo", null);
        });

        btnRegresar.addActionListener(e -> this.dispose());
    }
}
