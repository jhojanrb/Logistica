package Controller;

import Model.Enum.Rol;
import Model.Sesion;
import Model.Usuario;
import Service.UsuarioService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.example.logistica.HelloApplication;

import java.io.IOException;

public class RegistroController {

    @FXML
    private Label confirmPasswordError;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private Label emailError;

    @FXML
    private TextField emailField;

    @FXML
    private HBox loadingBox;

    @FXML
    private Hyperlink loginLink;

    @FXML
    private Label nombreError;

    @FXML
    private TextField nombreField;

    @FXML
    private Label passwordError;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button registerButton;

    @FXML
    private Label telefonoError;

    @FXML
    private TextField telefonoField;

    @FXML
    void handleGoToLogin(ActionEvent event) {

    }

    @FXML
    void handleRegister(ActionEvent event) {

        String nombre = nombreField.getText();
        String correo = emailField.getText();
        String password = passwordField.getText();
        String passwordConfirm = confirmPasswordField.getText();
        String telefono = telefonoField.getText();

        Usuario nuevoUsuario = new Usuario("U3", nombre, correo, password, telefono, Rol.USUARIO);

        // Guardar en la sesión global
        UsuarioService usuarioService = new UsuarioService();

        if(usuarioService.registrarUsuario(nuevoUsuario)){

            Sesion.getInstance().setUsuarioActual(nuevoUsuario);

            System.out.println("Usuario registrado correctamente " +  nuevoUsuario.getNombre());

            try {
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login.fxml"));
                Scene scene = new Scene(fxmlLoader.load(), 800, 800);

                Stage stage = new Stage();
                stage.setTitle("Home Administrador");
                stage.setMaximized(false);
                stage.setScene(scene);
                stage.show();

                // Cerrar la ventana de login
                Stage loginStage = (Stage) registerButton.getScene().getWindow();
                loginStage.close();


            } catch (IOException e) {
                e.printStackTrace();
            }
        }else{

            System.out.println("Error al registrar usuario");

        }

    }

}
