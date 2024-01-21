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
    private JFXButton mostrarConsumoButton;
    
    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    void mostrarAreas(ActionEvent event) {
      	 Stage stage = (Stage) mostrarAreasButton.getScene().getWindow();
         stage.close();
    }

    @FXML
    void mostrarConsumo(ActionEvent event) {
      	 Stage stage = (Stage) mostrarConsumoButton.getScene().getWindow();
         stage.close();
    }

    @FXML
    void mostrarDispositivos(ActionEvent event) {
      	 Stage stage = (Stage) mostrarDispostivosButton.getScene().getWindow();
         stage.close();
    }

}
