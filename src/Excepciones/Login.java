package Excepciones;

import java.util.HashMap;

public class Login {
    private HashMap<String, String> usuarios = new HashMap<>();

    public Login() {
        usuarios.put("usuario1", "123");
        usuarios.put("usuario2", "456");
    }

    public void login(String usuario, String password) throws UsuarioNoEncontrado {
        if(usuarios.containsKey(usuario) && usuarios.get(usuario).equals(password)){
            System.out.println("Usuario Logueado");
        }else{
            throw new UsuarioNoEncontrado("Usuario no encontrado");
        }
    }
}
