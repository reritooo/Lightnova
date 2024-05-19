package controlador;


import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXPasswordField;
import com.jfoenix.controls.JFXTextField;

import bbdd.MariaDB;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;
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
    
    @FXML
    private JFXButton volverButton;
    

    @FXML
    private Label labelMensajeAviso;

    String nombre;
    public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	private Stage stage;
	public void setStage(Stage stage) {
	    this.stage = stage;
	}

	
    

    @FXML
    void agregarInquilino(ActionEvent event) {
    	MariaDB mariadb = new MariaDB();
    	controladorVistaPrincipal controladorPrincipal = new controladorVistaPrincipal();
    	
    	
    	//Recogemos los atributos del inquilino
    	String nombre = textInquilino.getText();
    	String email = emailInquilino.getText();
    	String apellido = apellidoInquilino.getText();
    	String username = userNameInq.getText();
    	String contraseña = contraseñaInq.getText();
    
    	//Comprobamos si la contraseña tiene al menos 6 caracteres
    	if(contraseña.length() < 6) {
    		labelMensajeAviso.setText("La contraseña debe contener al menos 6 caracteres. Intentelo de nuevo.");
    	}else {

        	mariadb.agregarInquilinoPrincipal(nombre,apellido,email,username,contraseña);
        	
        	//controladorPrincipal.setNombreInquilino(nombre);
        	
            Stage stage = (Stage) botonFormulario.getScene().getWindow();
            stage.close();
    	}
        
    }

    
    @FXML
    void cargarPantallaUsuario(ActionEvent event) {
    	cerrarVentana(event);
    }//Funcion de volver a pantalla Usuario -- Boton Volver
    

	
    //Funcion Para cerrar ventana
    private void cerrarVentana(ActionEvent event) {
        Node source = (Node) event.getSource();
        stage = (Stage) source.getScene().getWindow();
        stage.close();
    }

}
