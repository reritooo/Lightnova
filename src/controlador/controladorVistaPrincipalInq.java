package controlador;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.jfoenix.controls.JFXButton;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

public class controladorVistaPrincipalInq {

    @FXML
    private Menu menuBar;

    @FXML
    private MenuItem cerrarSesionButton;

	public void setStage(Stage nuevaStage) {
		// TODO Auto-generated method stub
		
	}
	
	@FXML
	private JFXButton vercasabtn;
	@FXML
	private JFXButton verareasbtn;

	@FXML
	private ListView<String> listaView;

	// Supongamos que tienes una lista de casas y una lista de áreas
	private List<String> listaCasas = new ArrayList<>(Arrays.asList("Casa 1", "Casa 2", "Casa 3"));
	private List<String> listaAreas = new ArrayList<>(Arrays.asList("Área 1", "Área 2", "Área 3"));

	@FXML
	private void initialize() {
	    // Agregamos los manejadores de eventos a los botones
		vercasabtn.setOnAction(event -> mostrarCasas());
		verareasbtn.setOnAction(event -> mostrarAreas());
	}

	private void mostrarCasas() {
	    // Obtenemos una ObservableList a partir de la lista de casas
	    ObservableList<String> observableCasas = FXCollections.observableArrayList(listaCasas);
	    listaView.setItems(observableCasas);
	}

	private void mostrarAreas() {
	    // Obtenemos una ObservableList a partir de la lista de áreas
	    ObservableList<String> observableAreas = FXCollections.observableArrayList(listaAreas);
	    listaView.setItems(observableAreas);
	}
	
    @FXML
    void cerrarSesion(ActionEvent event) {	
        try {
            // Obtén el MenuItem que desencadenó el evento
            MenuItem menuItem = (MenuItem) event.getSource();

            // Obtén el Node que contiene el MenuItem
            Node node = menuItem.getParentPopup().getOwnerNode();

            // Obtén la escena desde el Node
            Scene scene = node.getScene();

            // Obtén el Stage desde la Scene
            Stage primaryStage = (Stage) scene.getWindow();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/LoginGUI.fxml"));

            LoginControlador control = new LoginControlador();
            
            control.setStage(primaryStage);
            loader.setController(control);

            Parent root = loader.load();
            
            Stage nuevaStage = new Stage();
            
            primaryStage.close();
            nuevaStage.setScene(new Scene(root));
            nuevaStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

	}
   

}
