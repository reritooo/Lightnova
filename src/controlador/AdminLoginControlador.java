package controlador;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class AdminLoginControlador{
	
	private Button btnAccederAdmin;
	
	private Stage stage;
			
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public Stage getStage() {
        return stage;
    }
    
    void abrirVentanaAdmin(ActionEvent event) {
    	try {
    	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/AdminGUI.fxml"));
	        AdminControlador controlAdmin = new AdminControlador();
	        loader.setController(controlAdmin);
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
	        controlAdmin.setStage(nuevaStage);
	        nuevaStage.show();
	        //Aqui termina la carga de la ventana

        } catch (IOException e) {
            e.printStackTrace();
        } 
    }
}