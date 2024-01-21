package controlador;

import java.io.IOException;

import com.google.gson.JsonObject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class AdminControlador {
	
	@FXML
	private Label lblNombreAdmin;

    private Stage stage;
    

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }
    
    private JsonObject datosAdmin;

    public void setDatosAdmin(JsonObject datosAdmin) {
        this.datosAdmin = datosAdmin;
        // Suponiendo que el nombre del usuario se guarda en la clave "nombre" en el JSON
        String nombre = datosAdmin.get("nombre").getAsString();
        lblNombreAdmin.setText("¡Bienvenido " + nombre + "!");
    }
    
    @FXML
    void CrearCasa(ActionEvent event) throws IOException {
    	FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/CrearCasaGUI.fxml"));
        CasaControlador controlCasa = new CasaControlador();
        loader.setController(controlCasa);
        Parent root = loader.load();

        Node source = (Node) event.getSource();
        stage = (Stage) source.getScene().getWindow();
        stage.close();

        Stage nuevaStage = new Stage();
        nuevaStage.setScene(new Scene(root));
        nuevaStage.show();
        controlCasa.setStage(nuevaStage);
    }
}