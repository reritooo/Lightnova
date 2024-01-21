package controlador;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;



public class controladorMasOpciones {

    @FXML
    private JFXButton mostrarDispostivosButton;

    @FXML
    private JFXButton mostrarAreasButton;

    @FXML
    private JFXButton bajoConsumoButton;
    
	private Stage stage;
	
	public void setStage(Stage stage) {
	    this.stage = stage;
	}

    @FXML
    void activarBajoConsumo(ActionEvent event) {

    }

    @FXML
    void mostrarPantallaDisp(ActionEvent event) {

    }

    @FXML
    void mostrarPantallaDispositivos(ActionEvent event) {

    }

}


