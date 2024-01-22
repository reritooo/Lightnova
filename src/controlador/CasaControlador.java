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
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXTextField;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pojo.Areas;
import pojo.Casa;
import pojo.Dispositivo;
import pojo.Usuario;

public class CasaControlador implements Initializable{
	
	private Stage stage;
    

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
    
    
    @Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
    	setListas();
	}
    
    ObservableList<String> ListaAreas2;
    ObservableList<String> ListaDisp2;
    
    @FXML
    //Abre la ventana para añadir Area
    void addAreas(ActionEvent event) {
    	try {
    		FXMLLoader loaderAddDisp = new FXMLLoader(getClass().getResource("/Vistas/PantallaAddArea.fxml"));
    		
    		controladorVistaAddArea controladorAddArea = new controladorVistaAddArea();
    		loaderAddDisp.setController(controladorAddArea);
    		
    		Parent vistaAddDisp = loaderAddDisp.load();
    		
    		ListaAreas2 = controladorAddArea.updateList();
    		updateListasAreas(ListaAreas2);
    		
    		Stage stageAddDisp = new Stage();
    		
    		
    		stageAddDisp.initModality(Modality.WINDOW_MODAL);
    		stageAddDisp.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageAddDisp.setScene(new Scene(vistaAddDisp));
    		stageAddDisp.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    }
    	
    	
}
    
    @FXML
    //Abre la ventana para añadir Dispositivos
    void addDispositivos(ActionEvent event) {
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
    		
    		ListaDisp2 = controladorAddDisp.updateList();
    		updateListasDisp(ListaDisp2);
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    	
    }
    
    
    public void updateListasAreas(ObservableList<String> items) {  	
    	ListaAreas.setItems(items);
    	ListaAreas.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    
    }
    
    public void updateListasDisp(ObservableList<String> items) {  	
    	ListaDispositivos.setItems(items);
    	ListaDispositivos.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    
    }
    
    //Funcion que settea las listas en la ventana de CrearcasaGUI
    public void setListas() {
    	Vector<Areas> areas = new Vector<Areas>();
    	
    	try(Reader reader = new FileReader("Areas.json")){
    		Gson gson = new Gson();
    		Type tipoListaAreas = new TypeToken<Vector<Areas>>(){}.getType();
    		areas = gson.fromJson(reader, tipoListaAreas);
    	}catch (IOException e) {
    		e.printStackTrace();
    	}
    	
    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresAreas= FXCollections.observableArrayList();
    	for (Areas area: areas) {
    		nombresAreas.add(area.getNombre());
    	}
    	
    	Vector<Dispositivo> dispositivos = new Vector<Dispositivo>();
    	
    	try(Reader reader2 = new FileReader("Dispositivos.json")){
    		Gson gson2 = new Gson();
    		Type tipoListaAreas = new TypeToken<Vector<Dispositivo>>(){}.getType();
    		dispositivos = gson2.fromJson(reader2, tipoListaAreas);
    	}catch (IOException e) {
    		e.printStackTrace();
    	}
    	
    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresDisp= FXCollections.observableArrayList();
    	for (Dispositivo dispositivo: dispositivos) {
    		nombresDisp.add(dispositivo.getNombre());
    	}
    	//Actualizamos el ListView
    	
    	updateListas(nombresAreas, nombresDisp);
    	
    }
    
    public void updateListas(ObservableList<String> items1, ObservableList<String> items2) {
    	updateListasAreas(items1);
    	updateListasDisp(items2);
    }
    
    @FXML
    void addCasa(ActionEvent event) {
        String email = EditTextEmailCasa.getText();
        String nombreCasa = EditTextNombreCasa.getText();

        Casa casa = new Casa();
        casa.setNombre(nombreCasa);
        casa.setAreas(cargarAreas());

        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setCasa(casa); 

        guardarUsuario(usuario);
        limpiarArchivos();
    }

    private List<Areas> cargarAreas() {
        try (Reader reader = new FileReader("Areas.json")) {
            Gson gson = new Gson();
            Type tipoListaAreas = new TypeToken<List<Areas>>(){}.getType();
            return gson.fromJson(reader, tipoListaAreas);
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    private List<Dispositivo> cargarDispositivos() {
        try (Reader reader = new FileReader("Dispositivos.json")) {
            Gson gson = new Gson();
            Type tipoListaDispositivos = new TypeToken<List<Dispositivo>>(){}.getType();
            return gson.fromJson(reader, tipoListaDispositivos);
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    private void guardarUsuario(Usuario usuario) {
        try (Writer writer = new FileWriter("Usuario.json")) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(usuario, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void limpiarArchivos() {
        try {
            new PrintWriter("Areas.json").close();
            new PrintWriter("Dispositivos.json").close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

}