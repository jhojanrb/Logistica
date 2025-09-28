// Usuario.java

package Model;

import Model.Enum.Rol;

public class Usuario {
    private String idUsuario;
    private String nombre;
    private String correo;
    private String telefono;
    private String contraseña;
    private Rol rol; // USUARIO o ADMIN

    public Usuario(String idUsuario, String nombre, String correo, String telefono, String contraseña, Rol rol) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.contraseña = contraseña;
        this.rol = rol;
    }

   //GET Y SET

    public String getIdUsuario() {
        return idUsuario;
    }



    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }



    public String getNombre() {
        return nombre;
    }



    public void setNombre(String nombre) {
        this.nombre = nombre;
    }



    public String getCorreo() {
        return correo;
    }



    public void setCorreo(String correo) {
        this.correo = correo;
    }



    public String getTelefono() {
        return telefono;
    }



    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }



    public String getContraseña() {
        return contraseña;
    }



    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }



    public Rol getRol() {
        return rol;
    }



    public void setRol(Rol rol) {
        this.rol = rol;
    }



    public boolean esAdmin() {
        return rol == Rol.ADMIN;
    }
}
