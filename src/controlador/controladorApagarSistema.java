package controlador;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;
import bbdd.MariaDB;
public class controladorApagarSistema {
	private Stage stage;
	
	public void setStage(Stage stage) {
	    this.stage = stage;
	}
    @FXML
    private JFXButton apagarSistemaButton;

    @FXML
    void apagarSistema(ActionEvent event) {
    	
    MariaDB mariadb = new MariaDB();
    mariadb.apagarSistema();
   	 Stage stage = (Stage) apagarSistemaButton.getScene().getWindow();
     stage.close();
    }

}
