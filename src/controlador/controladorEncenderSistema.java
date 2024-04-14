package controlador;


import java.util.List;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;
import pojo.Dispositivo;
import bbdd.MariaDB;
public class controladorEncenderSistema {

    @FXML
    private JFXButton encenderSistemaButton;
    
    List<Dispositivo> dispList;
    
    void pasarDatos(List<Dispositivo> dispositivos){
    	this.dispList = dispositivos;
    }

    @FXML
    void encenderSistema(ActionEvent event) {
    	
    	MariaDB mariadb = new MariaDB();
    	
    	 mariadb.encenderSistema();
      	 Stage stage = (Stage) encenderSistemaButton.getScene().getWindow();
         stage.close();
    }

	public void setStage(Stage primaryStage) {
		// TODO Auto-generated method stub
		
	}

}
