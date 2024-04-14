package controlador;

import com.jfoenix.controls.JFXButton;

import bbdd.MariaDB;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;
import bbdd.MariaDB;
public class controladorHighMode {

    @FXML
    private JFXButton altoConsumoButton;

    @FXML
    void altoConsumo(ActionEvent event) {
    	
    	MariaDB mariadb = new MariaDB();
    	
    	mariadb.activarAltoConsumo();
    	//Cerrar Ventana
        Stage stage = (Stage) altoConsumoButton.getScene().getWindow();
        stage.close();
    }

	public void setStage(Stage primaryStage) {
		// TODO Auto-generated method stub
		
	}

}
