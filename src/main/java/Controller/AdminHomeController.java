package Controller;

import Model.Sesion;
import Model.Usuario;
import Service.UsuarioService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class AdminHomeController {

    @FXML
    private Label activeDeliveryLabel;

    @FXML
    private Label adminNameLabel;

    @FXML
    private StackPane contentArea;

    @FXML
    private Button dashboardBtn;

    @FXML
    private ScrollPane dashboardContent;

    @FXML
    private Button deliveryBtn;

    @FXML
    private VBox deliveryContent;

    @FXML
    private LineChart<?, ?> deliveryTimesChart;

    @FXML
    private Label incidentsLabel;

    @FXML
    private Button logoutButton;

    @FXML
    private Label pendingShipmentsLabel;

    @FXML
    private ListView<?> recentActivitiesListView;

    @FXML
    private Button reportsBtn;

    @FXML
    private VBox reportsContent;

    @FXML
    private BarChart<?, ?> revenueChart;

    @FXML
    private PieChart servicesChart;

    @FXML
    private Button shipmentsBtn;

    @FXML
    private VBox shipmentsContent;

    @FXML
    private Label totalUsersLabel;

    @FXML
    private Button usersBtn;

    @FXML
    private VBox usersContent;


    @FXML
    public void initialize() {

        Usuario usuario = Sesion.getInstance().getUsuarioActual();
        if (usuario != null) {
            adminNameLabel.setText("Bienvenido " + usuario.getNombre());
        }else{
            adminNameLabel.setText("Sin sesion");
        }

    }

    @FXML
    void handleLogout(ActionEvent event) {

    }

    @FXML
    void showDashboard(ActionEvent event) {

    }

    @FXML
    void showDelivery(ActionEvent event) {

    }

    @FXML
    void showReports(ActionEvent event) {

    }

    @FXML
    void showShipments(ActionEvent event) {

    }

    @FXML
    void showUsers(ActionEvent event) {

    }

}
