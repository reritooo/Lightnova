package controlador;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class controladorApagarSistema {
	private Stage stage;
	
	public void setStage(Stage stage) {
	    this.stage = stage;
	}
    @FXML
    private JFXButton apagarSistemaButton;

    @FXML
    void apagarSistema(ActionEvent event) {
   	 Stage stage = (Stage) apagarSistemaButton.getScene().getWindow();
     stage.close();
    }

}
