package controlador;

/**
 * Sample Skeleton for 'firstGUI.fxml' Controller Class
 */

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class AdminControlador{
	
	private Stage stage;
	
	private LoginControlador loginControlador;
	
	public void setLoginControlador(LoginControlador loginControlador) {
        this.loginControlador = loginControlador;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }
}