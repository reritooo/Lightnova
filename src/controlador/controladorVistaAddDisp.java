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
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import pojo.Dispositivo;


public class controladorVistaAddDisp {

    @FXML
    private JFXTextField inputNombreDisp;

    @FXML
    private JFXTextField inputOwnerName;

    @FXML
    private JFXTextField inputAreaDisp;

    @FXML
    private JFXButton addNewDispButton;
 
    @FXML
    private JFXTextField inputConsumo;
    
    @FXML
    private Label labelAddDisp;
    
    private Stage stage;

    public Stage getStage() {
		return stage;
	}

	public void setStage(Stage stage) {
		this.stage = stage;
	}
	
	private controladorVistaPrincipal controladorPrincipal;
	
	public void setControladorPrincipal(controladorVistaPrincipal controladorPrincipal) {
        this.controladorPrincipal = controladorPrincipal;
    }

	@FXML
    void updateListDisp(ActionEvent event) throws IOException {
    	//Obtener los valores de los campos de texto
		String nombre = inputNombreDisp.getText();
		String propietario = inputOwnerName.getText();
		String area= inputAreaDisp.getText();
		String consumo = inputConsumo.getText();
		
		
		//Comprueba si los parametros tienen contenido
		if(nombre.isEmpty() || propietario.isEmpty() || area.isEmpty()|| consumo.isEmpty()) {
			labelAddDisp.setText("Debe rellenar todos los parametros");
		}else{
			
			Dispositivo dispositivo = new Dispositivo();
			dispositivo.setNombre(nombre);
			dispositivo.setPropietario(propietario);
			dispositivo.setArea(area);
			dispositivo.setConsumo(consumo);
			
			Gson gson = new GsonBuilder().setPrettyPrinting().create();
			JsonArray jsonArray = new JsonArray();
			JsonObject jsonObject = new JsonObject();
			
			try {
				File file = new File("Dispositivos.json");
				if (file.exists() && file.isFile()) {
					jsonArray = gson.fromJson(new FileReader(file), JsonArray.class);
					if (jsonArray == null) {
						jsonArray = new JsonArray();
					}
				}else {
					labelAddDisp.setText("Error: el archivo Dispositivos.json no existe");
					return;
				}
		}catch (IOException e) {
			jsonArray = new JsonArray();
			labelAddDisp.setText("Error al leer el archivo json: " + e.getMessage());
		}
			
		//Añademos las caracteristicas al JsonObject
		jsonObject.addProperty("nombre", dispositivo.getNombre());
		jsonObject.addProperty("propietario", dispositivo.getPropietario());
		jsonObject.addProperty("area", dispositivo.getArea());
		jsonObject.addProperty("consumo", dispositivo.getConsumo());
		
		
		//Añadimos el objeto al JsonArray
		jsonArray.add(jsonObject);
		
		//Reescribimos el Json
		try (FileWriter fileWriter = new FileWriter("Dispositivos.json")){
			fileWriter.write(gson.toJson(jsonArray));
			labelAddDisp.setText("Registro del elemento exitoso");
			
			//Cerramos la pestaña cuando se haya agregado el elemento
			Node source = (Node) event.getSource();
	        stage = (Stage) source.getScene().getWindow();
	        stage.close();
		}catch (Exception e) {
			labelAddDisp.setText("Error al guardar el archivo Json: " + e.getMessage());
		}
	
			
		}
	}


}




