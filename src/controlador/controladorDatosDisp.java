package controlador;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.google.gson.Gson;
import com.jfoenix.controls.JFXButton;

import bbdd.MariaDB;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import pojo.*;


public class controladorDatosDisp {

    @FXML
    private JFXButton volverButton;
    
    @FXML
    public ListView<String> listaDispositivos;

    @FXML
    void cargarPantallaUsuario(ActionEvent event) {

    }

	public void setStage(Stage primaryStage) {
		// TODO Auto-generated method stub
		
	}
	

	
    //Creamos el objeto MariaDB para llamar a las funciones
    static MariaDB mariadb = new MariaDB(); 
	
	
	 List<Dispositivo> listaDisp;
	
	
	public void setListaDisp(List<Dispositivo> disps) {
		//listaDisp = mariadb.obtenerDispositivos();
		this.listaDisp = disps;

    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresDisp= FXCollections.observableArrayList();
    	for (Dispositivo disp: listaDisp) {
    		nombresDisp.add(disp.getNombre());
    		
    	}
    	//Actualizamos el ListView
    	
    	updateListaDisp(nombresDisp);
	}

	public void updateListaDisp(ObservableList<String> items) {
    	listaDispositivos.setItems(items);
    	listaDispositivos.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    }
	


	
	
	private void initialize() {
		// TODO Auto-generated method stub
		
		//setListaDisp();
		//System.out.println(listaDisp);
	}
}