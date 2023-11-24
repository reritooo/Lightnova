package controlador;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class AdminLoginControlador{
	
	private Button btnAccederAdmin;
	
	private Stage stage;
	
	private LoginControlador loginControlador;
	
	private AdminControlador adminControlador;
	
	public void setAdminControlador(AdminControlador adminControlador){
		this.adminControlador = adminControlador;
	}
	public void setLoginControlador(LoginControlador loginControlador) {
		this.loginControlador = loginControlador;
	}
			
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public Stage getStage() {
        return stage;
    }
    
    public AdminLoginControlador() {
        // Configurar el controlador AdminControlador
        adminControlador = new AdminControlador();
        adminControlador.setAdminLoginControlador(this); // Configura el controlador de login
    }

    // Resto del código...

    @FXML
    void abrirVentanaAdmin(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/AdminGUI.fxml"));
            loader.setController(adminControlador);
            // Asigna el controlador
            Parent root = loader.load();

            // Cierra la ventana actual
            Node source = (Node) event.getSource();
            Stage currentStage = (Stage) source.getScene().getWindow();
            currentStage.close();

            // Muestra la nueva ventana
            Stage nuevaStage = new Stage();
            nuevaStage.setScene(new Scene(root));
            nuevaStage.show();

            // Configura la referencia de la Stage en el controlador de la nueva ventana
            adminControlador.setStage(nuevaStage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}