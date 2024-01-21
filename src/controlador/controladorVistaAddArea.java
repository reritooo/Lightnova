package controlador;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
<<<<<<< Updated upstream
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;
=======
import javafx.scene.control.Label;
>>>>>>> Stashed changes
import pojo.Areas;

public class controladorVistaAddArea {

    @FXML
    private JFXTextField inputNombreArea;

    @FXML
    private JFXTextField inputLugarArea;

    @FXML
    private JFXButton addNewAreaButton;

    @FXML
    private Label labelAdvise;
<<<<<<< Updated upstream
    
    private Stage stage;

    public Stage getStage() {
		return stage;
	}

	public void setStage(Stage stage) {
		this.stage = stage;
	}

	@FXML
=======

    @FXML
>>>>>>> Stashed changes
    void updateListArea(ActionEvent event) throws IOException {
    	//Obtener los valores de los campos de texto
    	
    	String nombre = inputNombreArea.getText();
    	String propietario = inputLugarArea.getText();
<<<<<<< Updated upstream
    	int numeroDispositivos = 0;
    	Double consumoTotal = 0.0;
    	//Comprobamos si tiene los datos ingresados
    	if(nombre.isEmpty() || propietario.isEmpty()) {
    		labelAdvise.setText("Debe rellenar correctamente los campos.");
=======
    	
    	//Comprobamos si tiene los datos ingresados
    	if(nombre.isEmpty() || propietario.isEmpty()) {
    		labelAdvise.setText("Hola1");
>>>>>>> Stashed changes
    	}else {
    		Areas area = new Areas();
			area.setNombre(nombre);
			area.setPropietario(propietario);
			
			Gson gson = new GsonBuilder().setPrettyPrinting().create();
			JsonArray jsonArray = new JsonArray();
			JsonObject jsonObject = new JsonObject();
			
			try {
				File file = new File("Areas.json");
				if (file.exists() && file.isFile()) {
					jsonArray = gson.fromJson(new FileReader(file), JsonArray.class);
					if (jsonArray == null) {
						jsonArray = new JsonArray();
					}
				}else {
					labelAdvise.setText("Error: El archivo Areas.json no existe");
					return;
				}
			}catch (IOException e) {
				jsonArray = new JsonArray();
				labelAdvise.setText("Error al leer el archivo Json: " + e.getMessage());
			}
			
			jsonObject.addProperty("nombre", area.getNombre());
			jsonObject.addProperty("propietario", area.getPropietario());
<<<<<<< Updated upstream
			jsonObject.addProperty("numeroElementos", numeroDispositivos);
			jsonObject.addProperty("consumoMedio", consumoTotal);
=======
>>>>>>> Stashed changes
			
			jsonArray.add(jsonObject);
			
			try (FileWriter fileWriter = new FileWriter("Areas.json")){
				fileWriter.write(gson.toJson(jsonArray));
				labelAdvise.setText("Registro exitoso Archivo Json guardado");
<<<<<<< Updated upstream
				
				//Cerramos la pestaña cuando se haya agregado el elemento
				Node source = (Node) event.getSource();
    	        stage = (Stage) source.getScene().getWindow();
    	        stage.close();
=======
>>>>>>> Stashed changes
			}catch (Exception e) {
				labelAdvise.setText("Error al guardar el archivo Json: " + e.getMessage());	
			}
    	}
    }

}

