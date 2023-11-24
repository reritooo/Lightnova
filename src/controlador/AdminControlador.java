package controlador;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class AdminControlador {
	
	private Button btnAccederMainAdmin;

    private Stage stage;
    
    private AdminLoginControlador adminlogincontrolador;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }
    
    public void setAdminLoginControlador(AdminLoginControlador adminlogincontrolador) {
    	this.adminlogincontrolador = adminlogincontrolador;
    }

    @FXML
    public void initialize() {
        
    }
}
