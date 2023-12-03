package controlador;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class controladorRoutine {

    @FXML
    private JFXButton showRoutineButton;

    @FXML
    void showRoutine(ActionEvent event) {
   	 Stage stage = (Stage) showRoutineButton.getScene().getWindow();
     stage.close();
    }

}
