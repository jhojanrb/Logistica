package Service;


import Model.Enum.Rol;
import Model.Usuario;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UsuarioService {
    private static Map<String, Usuario> usuarios = new HashMap<>();

    static {
        usuarios.put("user@mail.com",
            new Usuario("U1", "Carlos Perez", "user@mail.com", "1234567890", "1234", Rol.USUARIO));
        usuarios.put("admin@mail.com",
            new Usuario("A1", "Admin Master", "admin@mail.com", "0987654321", "admin", Rol.ADMIN));
        usuarios.put("user",
            new Usuario("U2", "JHOJAN", "user", "321622", "user", Rol.USUARIO));
        usuarios.put("admin",
                new Usuario("A2", "RAMIREZ", "admin", "321622", "admin", Rol.ADMIN));
    }

    // 🔹 Login
    public Usuario login(String correo, String password) {
        Usuario user = usuarios.get(correo);
        if (user != null && user.getContraseña().equals(password)) {
            return user;
        }
        return null;
    }

    // 🔹 Registrar un nuevo usuario
    public boolean registrarUsuario(Usuario nuevo) {
        if (usuarios.containsKey(nuevo.getCorreo())) {
            return false; // Ya existe
        }
        usuarios.put(nuevo.getCorreo(), nuevo);
        return true;
    }

    // 🔹 Eliminar usuario por correo
    public boolean eliminarUsuario(String correo) {
        return usuarios.remove(correo) != null;
    }

    // 🔹 Listar todos los usuarios
    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios.values());
    }

    // 🔹 Buscar usuario por correo
    public Usuario buscarPorCorreo(String correo) {
        return usuarios.get(correo);
    }
}
