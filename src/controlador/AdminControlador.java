package controlador;

import java.io.IOException;

import com.google.gson.JsonObject;

import bbdd.MariaDB;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import pojo.Admin;

public class AdminControlador {
	
	@FXML
	private Label lblNombreAdmin;

    private Stage stage;
    
    @FXML
    private MenuItem cerrarSesionButton;
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }
    
    public void setDatosAdmin(String email) {
        // Crear una instancia de TuClase
        MariaDB mariadb = new MariaDB();

        // Llamar al método obtenerNombreAdmin para obtener el nombre del administrador
        String nombreAdmin = mariadb.obtenerNombreAdmin(email);

        // Mostrar el nombre del administrador en el objeto lblNombreAdmin
        Label lblNombreAdmin = new Label();
        lblNombreAdmin.setText("¡Bienvenido " + nombreAdmin + "!");
        // Asegúrate de agregar el objeto lblNombreAdmin a tu escena
    }
/*    
    private JsonObject datosAdmin;

    public void setDatosAdmin(JsonObject datosAdmin) {
        this.datosAdmin = datosAdmin;
        // Suponiendo que el nombre del usuario se guarda en la clave "nombre" en el JSON
        String nombre = datosAdmin.get("nombre").getAsString();
        String email = datosAdmin.get("email").getAsString();
        lblNombreAdmin.setText("¡Bienvenido " + nombre + "!");
    }
*/
    
    //Funcion Para cerrar sesion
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