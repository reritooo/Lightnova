package controlador;

import java.util.ArrayList;
import java.util.List;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;
import pojo.Casa;
import bbdd.MariaDB;
public class controladorLowMode {

    @FXML
    private JFXButton bajoConsumoButton;
    
	controladorVistaPrincipal controladorPrincipal = new controladorVistaPrincipal();
	
	/*
	public List<Casa> casas = new ArrayList<>();
	
	casas = controladorPrincipal.getAreas();
	*/
	 
    private Stage stage;
	
	public void setStage(Stage stage) {
	    this.stage = stage;
	}
	
    @FXML
    void bajoConsumo(ActionEvent event) {
    	
    	MariaDB mariadb = new MariaDB();
    	
    	mariadb.activarBajoConsumo();
    	//Cerrar Ventana
        Stage stage = (Stage) bajoConsumoButton.getScene().getWindow();
        stage.close();
        
    }

}
