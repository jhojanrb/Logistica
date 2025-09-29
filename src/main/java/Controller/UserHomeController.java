package Controller;

import Model.Sesion;
import Model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class UserHomeController {

    @FXML
    private Label activeShipmentsLabel;

    @FXML
    private Button createBtn;

    @FXML
    private Label deliveredShipmentsLabel;

    @FXML
    private Button historyBtn;

    @FXML
    private Button logoutBtn;

    @FXML
    private Label noShipmentsLabel;

    @FXML
    private Button profileBtn;

    @FXML
    private Button quickTrackBtn;

    @FXML
    private Button quoteBtn;

    @FXML
    private VBox recentShipmentsContainer;

    @FXML
    private Label totalShipmentsLabel;

    @FXML
    private Button trackBtn;

    @FXML
    private TextField trackingField;

    @FXML
    private Button viewAllBtn;

    @FXML
    private Label welcomeLabel;

    @FXML
    private void initialize() {
        Usuario usuario = Sesion.getInstance().getUsuarioActual();
        if (usuario != null) {
            welcomeLabel.setText("Bienvenido " + usuario.getNombre());
        } else {
            welcomeLabel.setText("No hay sesión activa.");
        }
    }

    @FXML
    void handleCreateShipment(ActionEvent event) {

    }

    @FXML
    void handleHistory(ActionEvent event) {

    }

    @FXML
    void handleLogout(ActionEvent event) {

    }

    @FXML
    void handleProfile(ActionEvent event) {

    }

    @FXML
    void handleQuickTrack(ActionEvent event) {

    }

    @FXML
    void handleQuote(ActionEvent event) {

    }

    @FXML
    void handleTrack(ActionEvent event) {

    }

    @FXML
    void handleViewAll(ActionEvent event) {

    }

}
