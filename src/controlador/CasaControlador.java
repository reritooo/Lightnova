package controlador;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXTextField;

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
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pojo.Areas;
import pojo.Casa;
import pojo.Dispositivo;
import pojo.Usuario;

public class CasaControlador implements Initializable{
	
	private Stage stage;
    
	
	private static CasaControlador instance = null;
	 
	public static CasaControlador getInstance() {
	        if (instance == null) {
	            instance = new CasaControlador();
	        }
	        return instance;
	    }
	
    private CasaControlador() {
        // Constructor privado para evitar instanciación externa
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }
    
    @FXML
    private JFXListView<String> ListaAreas;

    @FXML
    private JFXListView<String> ListaDispositivos;
    
    @FXML
    private JFXTextField EditTextEmailCasa;
    
    @FXML
    private JFXTextField EditTextNombreCasa;
    
    
    //Listas para listView
    
    public List<Areas> areasList;
    public List<Dispositivo> dispList;
    
    //Getter y setters Listas
    public List<Areas> getAreasList() {
		return areasList;
	}

	public void setAreasList(List<Areas> areasList) {
		this.areasList = areasList;
	}

	public List<Dispositivo> getDispList() {
		return dispList;
	}

	public void setDispList(List<Dispositivo> dispList) {
		this.dispList = dispList;
	}
    
	
	
    //Funcion Para cerrarSesion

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
    
    //Funciones Para ListView Areas
    //-----------------------------------------------
    public void setListaDisp() {

    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresDisp= FXCollections.observableArrayList();
    	for (Dispositivo disp: dispList) {
    		nombresDisp.add(disp.getNombre() + " - " + disp.getTipo() + " - " + disp.getArea());
    	}
    	//Actualizamos el ListView
    	updateListaDisp(nombresDisp);
    }
    
    public void updateListaDisp(ObservableList<String> items) {
    	ListaDispositivos.setItems(items);
    	ListaDispositivos.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    }


	//Funciones ListView de Casas
    //--------------------------------------------------------------------
    public void setListaAreas() {

    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresAreas= FXCollections.observableArrayList();
    	for (Areas area: areasList) {
    		nombresAreas.add(area.getNombre());
    	}
    	//Actualizamos el ListView
    	updateListaAreas(nombresAreas);
    }
    
    public void updateListaAreas(ObservableList<String> items) {
    	ListaAreas.setItems(items);
    	ListaAreas.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    }
    
  //Boton de añadir CASA
  //--------------------------------
      @FXML
      void addCasa(ActionEvent event) {
          for (Areas area : areasList) {
              System.out.println(area.getNombre());
          }
      }
 
      //Boton de Añadir Area
//----------------------------------------------------------
    @FXML
    //Abre la ventana para añadir Area
    void addAreas(ActionEvent event) {
    	try {
    		FXMLLoader loaderAddDisp = new FXMLLoader(getClass().getResource("/Vistas/PantallaAddArea.fxml"));
    		
    		controladorVistaAddArea controladorAddArea = new controladorVistaAddArea();
    		loaderAddDisp.setController(controladorAddArea);
    		
    		Parent vistaAddDisp = loaderAddDisp.load();
    		
    		//ListaAreas2 = controladorAddArea.updateList();
    		//updateListasAreas(ListaAreas2);
    		
    		
    		Stage stageAddDisp = new Stage();
    		
    		
    		stageAddDisp.initModality(Modality.WINDOW_MODAL);
    		stageAddDisp.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageAddDisp.setScene(new Scene(vistaAddDisp));
    		stageAddDisp.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    }
    	
    	
}
    
    
    //Boton de Añadir Dispositivo
//----------------------------------------------------------
    @FXML
    public void addDispositivos(ActionEvent event) {
    	try {
    		FXMLLoader loaderAddDisp = new FXMLLoader(getClass().getResource("/Vistas/PantallaAddDisp.fxml"));
    		
    		controladorVistaAddDisp controladorAddDisp = new controladorVistaAddDisp();
    		loaderAddDisp.setController(controladorAddDisp);
    		
    		Parent vistaAddDisp = loaderAddDisp.load();

    		
    		
    		Stage stageAddDisp = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageAddDisp.initModality(Modality.WINDOW_MODAL);
    		stageAddDisp.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageAddDisp.setScene(new Scene(vistaAddDisp));
    		
    		
    		stageAddDisp.show();
    		
    		//ListaDisp2 = controladorAddDisp.updateList();
    		//updateListasDisp(ListaDisp2);
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    	
    }
        

    private void asociarDispositivosConAreas(List<Areas> areas, List<Dispositivo> dispositivos) {
        MariaDB mariaDB = new MariaDB(); // Crear una instancia de MariaDB
        mariaDB.asociarDispositivosConAreas(areas, dispositivos); // Llamar al método desde la instancia
    }

    private Usuario cargarUsuario(String email) {
        MariaDB mariaDB = new MariaDB(); // Crear una instancia de MariaDB
        return mariaDB.obtenerUsuario(email); // Llamar al método desde la instancia
    }


    private void actualizarCasaUsuario(Usuario usuario, Casa nuevaCasa) {
        MariaDB mariaDB = new MariaDB(); // Crear una instancia de MariaDB
        mariaDB.actualizarCasaUsuario(usuario, nuevaCasa); // Llamar al método desde la instancia
    }
    

    
    //Funcion para cerrar ventana
    //------------------------------------
    @FXML
    void VolverPantallaAdmin(ActionEvent event) throws IOException {
    	 FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/AdminGUI.fxml"));
         AdminControlador controlAdmin = new AdminControlador();
         loader.setController(controlAdmin);
         Parent root = loader.load();

         Node source = (Node) event.getSource();
         stage = (Stage) source.getScene().getWindow();
         stage.close();

         Stage nuevaStage = new Stage();
         nuevaStage.setScene(new Scene(root));
         nuevaStage.show();
         controlAdmin.setStage(nuevaStage);
    }

    @Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
    	areasList = new ArrayList<>();
    	dispList = new ArrayList<>();
    	setListaAreas();
    	setListaDisp();
    	
	}
    

}