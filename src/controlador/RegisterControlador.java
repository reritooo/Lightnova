package controlador;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class RegisterControlador {

    @FXML
    private Button btnRegistrar;

    private Stage stage;
    
    private LoginControlador loginControlador;

    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public void setLoginControlador(LoginControlador loginControlador) {
        this.loginControlador = loginControlador;
    }
    
    @FXML
    void abrirVentanaLogin(ActionEvent event) {
    	try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/LoginGUI.fxml"));
            loader.setController(loginControlador);
            Parent root = loader.load();
            loginControlador.setStage(new Stage());
            stage.close();
            loginControlador.getStage().setScene(new Scene(root));
            loginControlador.getStage().show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
