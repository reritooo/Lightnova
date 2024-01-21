package controlador;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;



public class controladorMasOpciones {

    @FXML
    private JFXButton mostrarDispostivosButton;

    @FXML
    private JFXButton mostrarAreasButton;

    @FXML
    private JFXButton bajoConsumoButton;
    
	private Stage stage;
	
	public void setStage(Stage stage) {
	    this.stage = stage;
	}

    @FXML
    void activarBajoConsumo(ActionEvent event) {
    	try {
    		Node source = (Node) event.getSource();
    		
    		Stage primaryStage = (Stage) source.getScene().getWindow();
    		
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaLowMode.fxml"));
			
			controladorLowMode control = new controladorLowMode();
			
			control.setStage(primaryStage);
			loader.setController(control);

			Parent root = loader.load();
			Stage nuevaStage = new Stage();
			
			nuevaStage.setScene(new Scene(root));
			nuevaStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
    }

    @FXML
    void mostrarPantallaDispositivos(ActionEvent event) {
    	try {
    		Node source = (Node) event.getSource();
    		
    		Stage primaryStage = (Stage) source.getScene().getWindow();
    		
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaDatosDisp.fxml"));
			
			controladorDatosDisp control = new controladorDatosDisp();
			
			control.setStage(primaryStage);
			loader.setController(control);

			Parent root = loader.load();
			Stage nuevaStage = new Stage();
			
			nuevaStage.setScene(new Scene(root));
			nuevaStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
    }

    @FXML
    void mostrarPantallaAreas(ActionEvent event) {
    	try {
    		Node source = (Node) event.getSource();
    		
    		Stage primaryStage = (Stage) source.getScene().getWindow();
    		
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaDatosArea.fxml"));
			
			controladorDatosArea control = new controladorDatosArea();
			
			control.setStage(primaryStage);
			loader.setController(control);

			Parent root = loader.load();
			Stage nuevaStage = new Stage();
			
			nuevaStage.setScene(new Scene(root));
			nuevaStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
    }
}


