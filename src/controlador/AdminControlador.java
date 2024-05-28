package controlador;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.jfoenix.controls.JFXButton;

import bbdd.MariaDB;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import pojo.Casa;

public class AdminControlador implements Initializable {
	
	@FXML
	private Label lblNombreAdmin;

    private Stage stage;
    
    @FXML
    private ListView<String> casasLista;
    
    public List<Casa> casasList = new ArrayList<>();
    
    @FXML
    private MenuItem cerrarSesionButton;
    
    @FXML
    private JFXButton EncenderButton;

    @FXML
    private JFXButton shutdownButton;
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }
    
    static String adminemail;
    
    static MariaDB mariadb = new MariaDB();  
    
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
    
    //Funciones ListView de Casas
    //--------------------------------------------------------------------
    public void setListaCasas() {
    	casasList = mariadb.Obtenercasas();
    	

    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresCasas= FXCollections.observableArrayList();
    	for (Casa casas: casasList) {
    		nombresCasas.add(casas.getNombre());
    	}
    	//Actualizamos el ListView
    	updateListaAreas(nombresCasas);
    }
    public void updateListaAreas(ObservableList<String> items) {
    	casasLista.setItems(items);
    	casasLista.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    }
    
    @FXML
    void encenderSistema(ActionEvent event) {
    	try {
        	FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaAdminOpciones.fxml"));
            controladorAdminOpciones controlOpciones = new controladorAdminOpciones();

          
            
            loader.setController(controlOpciones);
            controlOpciones.accionTipo("Encender Sistema");
            Parent root = loader.load();
            
            
            /*
            Node source = (Node) event.getSource();
            stage = (Stage) source.getScene().getWindow();
            stage.close();
			*/
            Stage nuevaStage = new Stage();
            nuevaStage.setScene(new Scene(root));
            nuevaStage.show();
            controlOpciones.setStage(nuevaStage);
    	
    	
    	}catch (Exception e) {
            e.printStackTrace();
        }

    }

    @FXML
    void apagarSistema(ActionEvent event) {
    	try {
        	FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaAdminOpciones.fxml"));
            controladorAdminOpciones controlOpciones = new controladorAdminOpciones();

          
            
            loader.setController(controlOpciones);
            controlOpciones.accionTipo("Apagar Sistema");
            Parent root = loader.load();
            /*
            Node source = (Node) event.getSource();
            stage = (Stage) source.getScene().getWindow();
            stage.close();
             */
            Stage nuevaStage = new Stage();
            nuevaStage.setScene(new Scene(root));
            nuevaStage.show();
            controlOpciones.setStage(nuevaStage);
    	
    	
    	}catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    //Funcion para crear una nueva casa
  //--------------------------------------------------------------------
    
    @FXML
    void CrearCasa(ActionEvent event) throws IOException {
    	FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/CrearCasaGUI.fxml"));
        CasaControlador controlCasa = CasaControlador.getInstance();

      
        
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

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
    	
    	setListaCasas();
	}
}