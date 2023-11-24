package controlador;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class LoginControlador {

    @FXML
    private Button btnEntrar;

    @FXML
    private Label LabelAccederAdmin;

    @FXML
    private Label LabelCrearCuenta;

    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }

    @FXML
    void abrirVentanaRegister(MouseEvent event) {
    	 try {
    		    //Elegimos la ventana a cargar y le pasamos la funcionalidad al nuevo controlador de la ventana
    	        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/RegisterGUI.fxml"));
    	        RegisterControlador controlRegister = new RegisterControlador();
    	        loader.setController(controlRegister);
      	        controlRegister.setLoginControlador(this);
      	        Parent root = loader.load();
      	        //Aqui termina la eleccion de ventana y el nuevo controlador
      	        
      	        //Sirve pare cerrar la ventana anterior y te vale para abrir la ventana que nueva que estas abriendo
      	        Node source = (Node) event.getSource();
    	        stage = (Stage) source.getScene().getWindow();
    	        stage.close();
    	        //Aqui termina el cerrar las ventanas
    	        
    	        //Carga la nueva ventana
    	        Stage nuevaStage = new Stage();
    	        nuevaStage.setScene(new Scene(root));     
    	        controlRegister.setStage(nuevaStage);
    	        nuevaStage.show();
    	        //Aqui termina la carga de la ventana

    	        
    	 	} catch (IOException e) {
    	        e.printStackTrace();
    	    }
    }

    @FXML
    void abrirVentanaLoginAdmin(MouseEvent event) {
        try {
        	//Elegimos la ventana a cargar y le pasamos la funcionalidad al nuevo controlador de la ventana
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/AdminLoginGUI.fxml"));
            AdminLoginControlador controlAdminLogin = new AdminLoginControlador();
            loader.setController(controlAdminLogin);
            controlAdminLogin.setLoginControlador(this);
            Parent root = loader.load();
            //Aqui termina la eleccion de ventana y el nuevo controlador
            
            //Sirve pare cerrar la ventana anterior y te vale para abrir la ventana que nueva que estas abriendo
            Node source = (Node) event.getSource();
	        stage = (Stage) source.getScene().getWindow();
            stage.close();
            //Aqui termina el cerrar las ventanas
            
            //Carga la nueva ventana
            Stage nuevaStage = new Stage();
            nuevaStage.setScene(new Scene(root));
            nuevaStage.show();
            controlAdminLogin.setStage(nuevaStage);
            //Aqui termina la carga de la ventana

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
