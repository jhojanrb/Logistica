package Service;


import Model.Enum.Rol;
import Model.Usuario;

import java.util.HashMap;
import java.util.Map;

public class UsuarioService {
    private static Map<String, Usuario> usuarios = new HashMap<>();

    static {
        usuarios.put("user@mail.com",
            new Usuario("U1", "Carlos Perez", "user@mail.com", "1234567890", "1234", Rol.USUARIO));
        usuarios.put("admin@mail.com",
            new Usuario("A1", "Admin Master", "admin@mail.com", "0987654321", "admin", Rol.ADMIN));
    }

    public Usuario login(String correo, String password) {
        Usuario user = usuarios.get(correo);
        if (user != null && user.getContraseña().equals(password)) {
            return user;
        }
        return null;
    }
}
