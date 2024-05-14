package controlador;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class controladorApagarSistInq {

    @FXML
    private JFXButton apagarSistInqButton;

    @FXML
    void apagarSistInq(ActionEvent event) {
   	 Stage stage = (Stage) apagarSistInqButton.getScene().getWindow();
     stage.close();
    }

}

