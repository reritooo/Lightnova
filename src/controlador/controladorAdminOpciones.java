package controlador;
import com.jfoenix.controls.JFXButton;

import bbdd.MariaDB;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public class controladorAdminOpciones {

    @FXML
    private JFXButton confirmarBoton;

    @FXML
    private JFXButton volverButton;

    private Stage stage;
    
    private static String opcion;
    
    MariaDB mariadb = new MariaDB();
    
    public static void accionTipo(String opcionInput) {
    	opcion = opcionInput;
    }
    
    @FXML
    void accionVentana(ActionEvent event) {
    	
    	if(opcion.equals("Encender Sistema")){
    		mariadb.encenderSistemaAdmin();
    		
            Node source = (Node) event.getSource();
            stage = (Stage) source.getScene().getWindow();
            stage.close();
    	}else {
    		mariadb.apagarSistemaAdmin();
    		
            Node source = (Node) event.getSource();
            stage = (Stage) source.getScene().getWindow();
            stage.close();
    	}
    }
    


    @FXML
    void cargarPantallaAdmin(ActionEvent event) {
        Node source = (Node) event.getSource();
        stage = (Stage) source.getScene().getWindow();
        stage.close();
    }

	public void setStage(Stage nuevaStage) {
		// TODO Auto-generated method stub
		
	}

}
