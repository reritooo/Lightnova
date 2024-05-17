package controlador;


import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXPasswordField;
import com.jfoenix.controls.JFXTextField;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import bbdd.MariaDB;
public class controladorAddInq {

    @FXML
    private JFXTextField textInquilino;

    @FXML
    private JFXButton botonFormulario;
    
    @FXML
    private JFXTextField emailInquilino;
    
    @FXML
    private JFXTextField apellidoInquilino;


    @FXML
    private JFXTextField userNameInq;
    
    @FXML
    private JFXPasswordField contraseñaInq;

    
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
    	String email = emailInquilino.getText();
    	String apellido = apellidoInquilino.getText();
    	String username = userNameInq.getText();
    	String contraseña = contraseñaInq.getText();
    
    	
    	MariaDB mariadb = new MariaDB();
    	
    	mariadb.agregarInquilinoPrincipal(nombre,apellido,email,username,contraseña);
    	
    	//controladorPrincipal.setNombreInquilino(nombre);
    	
        Stage stage = (Stage) botonFormulario.getScene().getWindow();
        stage.close();
        
    }


	public void setStage(Stage primaryStage) {
		// TODO Auto-generated method stub
		
	}

}
