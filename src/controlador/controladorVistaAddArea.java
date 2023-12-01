package controlador;


import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class controladorVistaAddArea {

    @FXML
    private JFXTextField inputNombreArea;

    @FXML
    private JFXTextField inputLugarArea;

    @FXML
    private JFXTextField inputAreaCreator;

    @FXML
    private JFXButton addNewAreaButton;

    @FXML
    void updateListArea(ActionEvent event) {
    	 Stage stage = (Stage) inputNombreArea.getScene().getWindow();
         stage.close();
    }

}
