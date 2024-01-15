package controlador;


import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;


public class controladorVistaAddArea {

    @FXML
    private JFXTextField inputNombreArea;

    @FXML
    private JFXTextField inputAreaCreator;

    @FXML
    private JFXButton addNewAreaButton;
    
    @FXML
    private Label labelAdvise;

    @FXML
    void updateListArea(ActionEvent event) {
    	//Obtenemos los datos de la encuesta
    	String nombreArea = inputNombreArea.getText();
    	String creadorArea = inputAreaCreator.getText();
    	
    	//Verificar que los datos no esten vacios
    	if(nombreArea.isEmpty() || creadorArea.isEmpty()) {
    		labelAdvise.setText("Todos los campos deben contener la informacion pertinente. \nIntentelo otra vez");
    	}else {
    		labelAdvise.setText("Hola");
    	}
    	
    	
	   	Stage stage = (Stage) inputNombreArea.getScene().getWindow();
	    stage.close();
    }

}
