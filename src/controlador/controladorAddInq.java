package controlador;


import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

public class controladorAddInq {

    @FXML
    private JFXTextField textInquilino;

    @FXML
    private JFXButton botonFormulario;
    
    public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	String nombre;
    

    @FXML
    void agregarInquilino(ActionEvent event) {
    	
    	controladorVistaPrincipal controladorPrincipal = new controladorVistaPrincipal();
    	
    	String nombre = textInquilino.getText();
    	
    	controladorPrincipal.setNombreInquilino(nombre);
    	
        Stage stage = (Stage) botonFormulario.getScene().getWindow();
        stage.close();
        
    }


	public void setStage(Stage primaryStage) {
		// TODO Auto-generated method stub
		
	}

}
