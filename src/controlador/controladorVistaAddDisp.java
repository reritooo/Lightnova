package controlador;

import java.io.*;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Vector;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import pojo.Areas;
import pojo.Dispositivo;

public class controladorVistaAddDisp implements Initializable {
    @FXML
    private JFXTextField inputNombreDisp;

    @FXML
    private JFXButton addNewDispButton;

    @FXML
    private Label labelAddDisp;

    @FXML
    private ChoiceBox<String> selectArea;

    @FXML
    private ChoiceBox<String> selectTipoDisp;
    
    @FXML
    private JFXButton BtnSalir;
    
     

    @FXML
    void VolverPantallaAddCasa(ActionEvent event) {
        // Obtiene el nodo que disparó el evento
        Node source = (Node) event.getSource();
        // Obtiene la ventana (Stage) a partir del nodo
        Stage stage = (Stage) source.getScene().getWindow();
        // Cierra la ventana
        stage.close();
    }

    @FXML
    void updateListDisp(ActionEvent event) {
    	String nombreDisp = inputNombreDisp.getText();
    	if(!nombreDisp.equals("") || nombreDisp.length() < 25) {
    		String areaDisp = selectArea.getValue();
    		if(areaDisp != null) {
            	String TipoSensor = selectTipoDisp.getValue();
            	if(TipoSensor != null) {
                	Dispositivo dispNuevo = new Dispositivo();
                	dispNuevo.setNombre(nombreDisp);
                	dispNuevo.setArea(areaDisp);
                	dispNuevo.setTipo(TipoSensor);
                	CasaControlador controladorcasa = CasaControlador.getInstance();
                	controladorcasa.dispList.add(dispNuevo);
                	controladorcasa.setListaDisp();
                    // Obtiene el nodo que disparó el evento
                    Node source = (Node) event.getSource();
                    // Obtiene la ventana (Stage) a partir del nodo
                    Stage stage = (Stage) source.getScene().getWindow();
                    // Cierra la ventana
                    stage.close();
            	}else {
            		labelAddDisp.setText("Seleccione el tipo de  dispositivo.");
            	}
    		}else {
    			labelAddDisp.setText("Seleccione un area para el dispositivo.");
    		}

    	}else {
    		labelAddDisp.setText("Introduzca un Nombre de Dispositivo.");
    	}
    	
    	
    	

    	
    	
    }
    
    public void cargarOpcionesAreas() {
    	CasaControlador controladorcasa = CasaControlador.getInstance();
    	List<Areas> areasTotales = controladorcasa.getAreasList();
    	for(Areas area: areasTotales) {
    		selectArea.getItems().add(area.getNombre());
    	}
    
    }
    
    public void cargarOpcionesDisp() {
    	selectTipoDisp.getItems().add("Sensor de Luz");
    	selectTipoDisp.getItems().add("Temperatura y Humedad");
    	selectTipoDisp.getItems().add("Calidad del Aire");
    	
    }

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		cargarOpcionesAreas();
		cargarOpcionesDisp();
	}
}