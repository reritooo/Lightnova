package controlador;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jfoenix.controls.JFXButton;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pojo.Areas;
import pojo.Dispositivo;

public class controladorVistaPrincipal implements Initializable {

    @FXML 
    public ListView<String> dispositivosLista;

    @FXML
    private JFXButton shutdownButton;

    @FXML
    private JFXButton lowModeButton;

    @FXML
    private JFXButton addDispButton;

    @FXML
    private JFXButton addAreaButton;

    @FXML
    private JFXButton masInfoButton;

    @FXML
    private JFXButton updateButton;

    @FXML
    public ListView<String> areasLista;
    
    @FXML
    private LineChart<Double, Double> tablaConsumo;
    
    private Stage stage;
    
    @FXML
	private LoginControlador loginControlador;
    
    public void setLoginControlador(LoginControlador loginControlador){
		this.loginControlador = loginControlador;
	}
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public Stage getStage() {
        return stage;
    }

    @FXML
    void addArea(ActionEvent event) {
    	try {
    		FXMLLoader loaderAddArea = new FXMLLoader(getClass().getResource("/Vistas/PantallaAddArea.fxml"));
    		
    		controladorVistaAddArea controladorAddArea = new controladorVistaAddArea();
    		loaderAddArea.setController(controladorAddArea);
    		
    		Parent vistaAddArea = loaderAddArea.load();
    		
    		
    		Stage stageAddArea = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageAddArea.initModality(Modality.WINDOW_MODAL);
    		stageAddArea.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageAddArea.setScene(new Scene(vistaAddArea));
    		stageAddArea.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    

    //Al pulsar el boton Añadir Dispositivo, nos despliega una nueva pantalla, con varios TextField
    @FXML
    void addDisp(ActionEvent event) {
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
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    


    @FXML
    void lowModeSystem(ActionEvent event) {
    	try {
    		FXMLLoader loaderBajoConsumo = new FXMLLoader(getClass().getResource("/Vistas/PantallaLowMode.fxml"));
    		
    		controladorLowMode controladorBajoConsumo = new controladorLowMode();
    		loaderBajoConsumo.setController(controladorBajoConsumo);
    		
    		Parent vistaBajoConsumo = loaderBajoConsumo.load();
    		
    		
    		Stage stageBajoConsumo = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageBajoConsumo.initModality(Modality.WINDOW_MODAL);
    		stageBajoConsumo.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageBajoConsumo.setScene(new Scene(vistaBajoConsumo));
    		stageBajoConsumo.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }

    @FXML
    void masInfo(ActionEvent event) {
    	try {
    		FXMLLoader loaderMasInfo = new FXMLLoader(getClass().getResource("/Vistas/PantallaMasInfo.fxml"));
    		
    		controladorMasInfo controladorMasInfo = new controladorMasInfo();
    		loaderMasInfo.setController(controladorMasInfo);
    		
    		Parent vistaMasInfo = loaderMasInfo.load();
    		
    		
    		Stage stageMasInfo = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageMasInfo.initModality(Modality.WINDOW_MODAL);
    		stageMasInfo.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageMasInfo.setScene(new Scene(vistaMasInfo));
    		stageMasInfo.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}

    }

    @FXML
    void shutdownSystem(ActionEvent event) {
    	try {
    		FXMLLoader loaderApagarSistema = new FXMLLoader(getClass().getResource("/Vistas/PantallaApagarSistema.fxml"));
    		
    		controladorApagarSistema controladorApagarSistema = new controladorApagarSistema();
    		loaderApagarSistema.setController(controladorApagarSistema);
    		
    		Parent vistaApagarSistema = loaderApagarSistema.load();
    		
    		
    		Stage stageApagarSistema = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageApagarSistema.initModality(Modality.WINDOW_MODAL);
    		stageApagarSistema.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageApagarSistema.setScene(new Scene(vistaApagarSistema));
    		stageApagarSistema.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    //Prueba para actualizar la vista principal pulsando el boton de actualizar
    @FXML
    void updateSystem(ActionEvent event) {
    	updateView();
    	/*
    	try {
    		FXMLLoader loaderActualizarApp = new FXMLLoader(getClass().getResource("/Vistas/PantallaActualizarApp.fxml"));
    		
    		controladorActualizarApp controladorActualizarApp = new controladorActualizarApp();
    		loaderActualizarApp.setController(controladorActualizarApp);
    		
    		Parent vistaActualizarApp = loaderActualizarApp.load();
    		
    		
    		
    		Stage stageActualizarApp = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageActualizarApp.initModality(Modality.WINDOW_MODAL);
    		stageActualizarApp.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageActualizarApp.setScene(new Scene(vistaActualizarApp));
    		stageActualizarApp.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	*/
		
    }
    
    void updateView() {
    	setListaAreas();
    	setListaDisp();
    }
    
	//Metodo para agregar elementos a la ListView de Dispositivos
    public void setListaDisp() {
    	Vector<Dispositivo> dispositivos = new Vector<Dispositivo>();
    	
    	try(Reader reader = new FileReader("Dispositivos.json")){
    		Gson gson = new Gson();
    		Type tipoListaDispositivos = new TypeToken<Vector<Dispositivo>>(){}.getType();
    		dispositivos = gson.fromJson(reader, tipoListaDispositivos);
    	}catch (IOException e) {
    		e.printStackTrace();
    	}
    	
    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresDisp = FXCollections.observableArrayList();
    	for (Dispositivo dispositivo: dispositivos) {
    		nombresDisp.add(dispositivo.getNombre());
    	}
    	//Actualizamos el ListView
    	updateListaDisp(nombresDisp);
    }
    
    public void updateListaDisp(ObservableList<String> items) {    
    	dispositivosLista.setItems(items);       
    }

    
    //Metodo para agregar elementos a la ListView de Areas
    public void setListaAreas() {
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
    	//Actualizamos el ListView
    	updateListaAreas(nombresAreas);
    }
    
    public void updateListaAreas(ObservableList<String> items) {
    	areasLista.setItems(items);
    }
    
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		//Generamos las vistas de la listas con el inicializador
		setListaDisp();
		setListaAreas();
	}
    
    																																																				

}
