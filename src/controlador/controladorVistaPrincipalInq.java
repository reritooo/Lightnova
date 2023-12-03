package controlador;
import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class controladorVistaPrincipalInq {

    @FXML 
    public ListView<String> dispositivosLista;

    @FXML
    private JFXButton shutdownButton;

    @FXML
    private JFXButton showRoutineButton;
    
    @FXML
    private JFXButton showNotificationsButton;

    @FXML
    public ListView<String> areasLista;

    @FXML
    void shutdownSystem(ActionEvent event) {
    	try {
    		FXMLLoader loaderApagarSistInq = new FXMLLoader(getClass().getResource("/application/PantallaApagarSistemaInq.fxml"));
    		
    		controladorApagarSistInq controladorApagarSistInq = new controladorApagarSistInq();
    		loaderApagarSistInq.setController(controladorApagarSistInq);
    		
    		Parent vistaApagarSistInq = loaderApagarSistInq.load();
    		
    		
    		
    		Stage stageApagarSistInq = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageApagarSistInq.initModality(Modality.WINDOW_MODAL);
    		stageApagarSistInq.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageApagarSistInq.setScene(new Scene(vistaApagarSistInq));
    		stageApagarSistInq.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }

   
    
    //Metodo para agregar elementos a la ListView de Dispositivos
    public void setListaDisp(String item) {
    	dispositivosLista.getItems().add(item);
    }
    
    																																																				

}


