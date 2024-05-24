package controlador;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.jfoenix.controls.JFXTextField;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import pojo.Areas;

public class controladorVistaAddArea {

    @FXML
    private JFXTextField inputNombreArea;

    @FXML
    private Label labelAdvise;

    private Stage stage;

    private ObservableList<String> Lista; // Inicializa la lista aquí

    public controladorVistaAddArea() {
        Lista = FXCollections.observableArrayList(); // Inicializa la lista vacía en el constructor
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    
    //Funcio que devuelve un objeto nuevo de tipo Areas
    @FXML	
    public Areas updateList(Areas area) {
		
    	return area;
        
    }


    @FXML
    void updateListArea(ActionEvent event) {
    	String nombreArea = inputNombreArea.getText();
    	if(!nombreArea.equals("")) {
        	
        	Areas areaNueva = new Areas();
        	areaNueva.setNombre(nombreArea);
        	
        	CasaControlador controladorcasa = CasaControlador.getInstance();
       
        	
        	controladorcasa.areasList.add(areaNueva);
        	
        	controladorcasa.setListaAreas();
        	//System.out.println(areaNueva.getNombre());
        	
            // Obtiene el nodo que disparó el evento
            Node source = (Node) event.getSource();
            // Obtiene la ventana (Stage) a partir del nodo
            Stage stage = (Stage) source.getScene().getWindow();
            // Cierra la ventana
            stage.close();
    	}else {
    		labelAdvise.setText("Debe introducir un nombre para el area");
    	}

    	
    	
    }

    
    //Boton de Salir de la pantalla
    @FXML
    void VolverPantallaAddCasa(ActionEvent event) {
        // Obtiene el nodo que disparó el evento
        Node source = (Node) event.getSource();
        // Obtiene la ventana (Stage) a partir del nodo
        Stage stage = (Stage) source.getScene().getWindow();
        // Cierra la ventana
        stage.close();
    }
}
