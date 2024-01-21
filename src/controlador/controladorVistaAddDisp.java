package controlador;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import pojo.Areas;
import pojo.Dispositivo;

<<<<<<< Updated upstream

public class controladorVistaAddDisp implements Initializable {
=======
public class controladorVistaAddDisp {
>>>>>>> Stashed changes

    @FXML
    private JFXTextField inputNombreDisp;

    @FXML
    private JFXTextField inputOwnerName;

    @FXML
    private JFXTextField inputAreaDisp;

    @FXML
    private JFXButton addNewDispButton;
<<<<<<< Updated upstream
 
    @FXML
    private JFXTextField inputConsumo;
    
    @FXML
    private Label labelAddDisp;
    
    @FXML
    private ChoiceBox<String> selectArea;
    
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
=======

    @FXML
    private JFXTextField inputConsumo;

    @FXML
    void updateListDisp(ActionEvent event) {
    	

>>>>>>> Stashed changes
    }

	@FXML
    void updateListDisp(ActionEvent event) throws IOException {
    	//Obtener los valores de los campos de texto
		String nombre = inputNombreDisp.getText();
		String propietario = inputOwnerName.getText();
		String consumotext = inputConsumo.getText();		
		String seleccionArea = selectArea.getValue();
        Boolean encendido = true;
		//Comprueba si los parametros tienen contenido
		if(nombre.isEmpty() || propietario.isEmpty() || seleccionArea == null || consumotext.isEmpty()) {
			labelAddDisp.setText("Debe rellenar todos los parametros");
		}else{
			
			Double consumo = Double.parseDouble(consumotext);
			
			Dispositivo dispositivo = new Dispositivo();
			dispositivo.setNombre(nombre);
			dispositivo.setPropietario(propietario);
			dispositivo.setArea(seleccionArea);
			dispositivo.setConsumo(consumo);
			dispositivo.setEncendido(encendido);
			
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
		jsonObject.addProperty("encendido", encendido);
		
		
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
		actualizarConsumoAreas(dispositivo.getArea());
			
		}
	}
	
	public void ListaAreas() {
		Vector<Areas> areas = new Vector<Areas>();
		try(Reader reader = new FileReader("Areas.json")){
			Gson gson = new Gson();
			Type tipoListaAreas = new TypeToken<Vector<Areas>>(){}.getType();
			
			areas = gson.fromJson(reader, tipoListaAreas);
		}catch (IOException e) {
			e.printStackTrace();
		}
		for (Areas area: areas) {
			selectArea.getItems().add(area.getNombre());
		}
		
	}
	
	public void actualizarConsumoAreas(String areaInput) {
		Vector<Dispositivo> dispositivos = new Vector<Dispositivo>();
		try(Reader reader = new FileReader("Dispositivos.json")){
			Gson gson = new Gson();
			Type tipoListaDisp = new TypeToken<Vector<Dispositivo>>(){}.getType();
			
			dispositivos = gson.fromJson(reader, tipoListaDisp);
		}catch (IOException e) {
			e.printStackTrace();
		}
		//Calculamos el nuevo consumo Medio del area del dispositivo creado
		Double consumoTotal = 0.0;
		for (Dispositivo dispositivo: dispositivos) {
			if(dispositivo.getArea().equals(areaInput)) {
				consumoTotal = consumoTotal + dispositivo.getConsumo();
			}
		}
		
		try(FileReader fileReader = new FileReader("Areas.json")){
			JsonObject jsonObject = JsonParser.parseReader(fileReader).getAsJsonObject();
			
			if(jsonObject.has("consumoMedio")) {
				Vector<Areas> areas = new Vector<Areas>();
				try(Reader reader = new FileReader("Areas.json")){
					Gson gson2 = new Gson();
					Type tipoListaAreas = new TypeToken<Vector<Areas>>(){}.getType();
					
					areas = gson2.fromJson(reader, tipoListaAreas);
				}
				
				for(Areas area:areas) {
					if(area.getNombre().equals(areaInput)) {
						jsonObject.addProperty("consumoMedio", consumoTotal);
					}
				}

			}else {
				System.out.println("Error");
				return;
			}
			try(FileWriter fileWriter = new FileWriter("Areas.json")){
				Gson gson1 = new Gson();
				gson1.toJson(jsonObject, fileWriter);
			}
		}catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		ListaAreas();
	}

}



<<<<<<< Updated upstream

=======
>>>>>>> Stashed changes
