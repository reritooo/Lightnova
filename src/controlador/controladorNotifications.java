package controlador;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class controladorNotifications {

    @FXML
    private JFXButton showNotificationsButton;

    @FXML
    void showNotifications(ActionEvent event) {
   	 Stage stage = (Stage) showNotificationsButton.getScene().getWindow();
     stage.close();
    }

}
