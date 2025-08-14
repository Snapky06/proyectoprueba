package project;

public class UsuarioLimitado extends LogicaUsuario {
    
    public UsuarioLimitado(String nombre, String user, String pass, int edad) {
        super("Limitado", nombre, user, pass, edad);
    }
}