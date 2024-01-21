package controlador;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class controladorLowMode {

    @FXML
    private JFXButton bajoConsumoButton;
    
	private Stage stage;
	
	public void setStage(Stage stage) {
	    this.stage = stage;
	}
    

    @FXML
    void bajoConsumo(ActionEvent event) {
        Stage stage = (Stage) bajoConsumoButton.getScene().getWindow();
        stage.close();
    }

}
