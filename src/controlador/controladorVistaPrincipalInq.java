package controlador;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

public class controladorVistaPrincipalInq {

    @FXML
    private Menu menuBar;

    @FXML
    private MenuItem cerrarSesionButton;

	public void setStage(Stage nuevaStage) {
		// TODO Auto-generated method stub
		
	}
	
    @FXML
    void cerrarSesion(ActionEvent event) {	
        try {
            // Obtén el MenuItem que desencadenó el evento
            MenuItem menuItem = (MenuItem) event.getSource();

            // Obtén el Node que contiene el MenuItem
            Node node = menuItem.getParentPopup().getOwnerNode();

            // Obtén la escena desde el Node
            Scene scene = node.getScene();

            // Obtén el Stage desde la Scene
            Stage primaryStage = (Stage) scene.getWindow();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/LoginGUI.fxml"));

            LoginControlador control = new LoginControlador();
            
            control.setStage(primaryStage);
            loader.setController(control);

            Parent root = loader.load();
            
            Stage nuevaStage = new Stage();
            
            primaryStage.close();
            nuevaStage.setScene(new Scene(root));
            nuevaStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

	}
   

}
