package Controller;


import Model.Sesion;
import Model.Usuario;
import Service.UsuarioService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import org.example.logistica.HelloApplication;

import java.io.IOException;

public class LoginController {

    @FXML
    private Button btnIniciarSesion;

    @FXML
    private CheckBox cbRecordarSesion;

    @FXML
    private Label lblMensaje;

    @FXML
    private Hyperlink linkOlvidePassword;

    @FXML
    private Hyperlink linkRegistrarse;

    @FXML
    private RadioButton rbAdministrador;

    @FXML
    private RadioButton rbUsuario;

    @FXML
    private ToggleGroup tipoUsuario;

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;

    private UsuarioService usuarioService = new UsuarioService();

    @FXML
    private void handleLogin() {
        String correo = txtEmail.getText();
        String password = txtPassword.getText();

        Usuario usuario = usuarioService.login(correo, password);

        if (usuario != null) {

            Sesion.getInstance().setUsuarioActual(usuario);
            lblMensaje.setText("Bienvenido " + usuario.getNombre());
            System.out.println(usuario.getNombre() + " Bienvenido " + usuario.getRol());

            if (usuario.getRol() == Model.Enum.Rol.ADMIN) {
                // TODO: abrir vista admin.fxml

                try {
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("admin-home.fxml"));
                    Scene scene = new Scene(fxmlLoader.load(), 1280, 720);

                    Stage stage = new Stage();
                    stage.setTitle("Home Administrador");
                    stage.setMaximized(false);
                    stage.setScene(scene);
                    stage.show();

                    // Cerrar la ventana de login
                    Stage loginStage = (Stage) btnIniciarSesion.getScene().getWindow();
                    loginStage.close();


                } catch (IOException e) {
                    e.printStackTrace();
                }


            } else {
                // TODO: abrir vista usuario.fxml

                try {
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("user-home.fxml"));
                    Scene scene = new Scene(fxmlLoader.load(), 1280, 720);

                    Stage stage = new Stage();
                    stage.setTitle("Home Usuario");
                    stage.setMaximized(false);
                    stage.setScene(scene);
                    stage.show();

                    // Cerrar la ventana de login
                    Stage loginStage = (Stage) btnIniciarSesion.getScene().getWindow();
                    loginStage.close();


                } catch (IOException e) {
                    e.printStackTrace();
                }

            }

        } else {
            lblMensaje.setText("Credenciales inválidas.");
            System.out.println("Usuario no encontrado");
        }
    }

    public void handleRegister(ActionEvent actionEvent) {

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("registro.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 1280, 720);

            Stage stage = new Stage();
            stage.setTitle("Registro");
            stage.setMaximized(false);
            stage.setScene(scene);
            stage.show();

            // Cerrar la ventana de login
            Stage loginStage = (Stage) linkRegistrarse.getScene().getWindow();
            loginStage.close();


        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void handleForgotPassword(ActionEvent actionEvent) {

        // Listar todos los usuarios (quemados + nuevos)
        System.out.println("Usuarios en el sistema:");
        for (Usuario u : usuarioService.listarUsuarios()) {
            System.out.println(u.getIdUsuario() + " - " + u.getNombre() + " - " + u.getCorreo());
        }
    }
}
