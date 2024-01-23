package controlador;


import java.util.List;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;
import pojo.Dispositivo;

public class controladorEncenderSistema {

    @FXML
    private JFXButton encenderSistemaButton;
    
    List<Dispositivo> dispList;
    
    void pasarDatos(List<Dispositivo> dispositivos){
    	this.dispList = dispositivos;
    }

    @FXML
    void encenderSistema(ActionEvent event) {
    	
    }

	public void setStage(Stage primaryStage) {
		// TODO Auto-generated method stub
		
	}

}
