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

    @FXML private JFXTextField inputNombreDisp, inputConsumo, inputTemperatura, inputCalidad;
    @FXML private ChoiceBox<String> selectArea;
    @FXML private Label labelAddDisp;

    private Stage stage;
    
    CasaControlador controladorCasa = new CasaControlador();
    

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarListaAreas();
    }
    
public ObservableList<String> Lista;
	
	private controladorVistaPrincipal controladorPrincipal;
	
	public void setControladorPrincipal(controladorVistaPrincipal controladorPrincipal) {
        this.controladorPrincipal = controladorPrincipal;
    }

	

    public ObservableList<String> updateList() throws IOException {
		
		Vector<Dispositivo> dispositivos = new Vector<Dispositivo>();
		
    	try(Reader reader = new FileReader("Dispositivos.json")){
    		Gson gson2 = new Gson();
    		Type tipoListaAreas = new TypeToken<Vector<Dispositivo>>(){}.getType();
    		dispositivos = gson2.fromJson(reader, tipoListaAreas);
    	}catch (IOException e) {
    		e.printStackTrace();
    	}
    	
    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresDisp= FXCollections.observableArrayList();
    	for (Dispositivo dispositivo: dispositivos) {
    		nombresDisp.add(dispositivo.getNombre());
    	}
    	//Devolvemos el ObservableList
    	Lista = nombresDisp;
    	return Lista;	
	}

    public void ListaAreas() {
        Vector<Dispositivo> dispositivos;
        try (Reader reader = new FileReader("Dispositivos.json")) {
            Type tipoListaAreas = new TypeToken<Vector<Dispositivo>>(){}.getType();
            dispositivos = new Gson().fromJson(reader, tipoListaAreas);
            for (Dispositivo dispositivo: dispositivos) {
                selectArea.getItems().add(dispositivo.getNombre());
            }
        } catch (IOException e) {
            labelAddDisp.setText("Error al cargar las áreas: " + e.getMessage());
        }
    }


    @FXML
    void updateListDisp(ActionEvent event) {
        String nombre = inputNombreDisp.getText();
        String consumoText = inputConsumo.getText();
        String seleccionArea = selectArea.getValue();
        String temperaturaText = inputTemperatura.getText();
        String calidadText = inputCalidad.getText();

        if(nombre.isEmpty() || consumoText.isEmpty() || seleccionArea == null ||
           temperaturaText.isEmpty() || calidadText.isEmpty()) {
            labelAddDisp.setText("Debe rellenar todos los parametros");
            return;
        }

        try {
            double consumo = Double.parseDouble(consumoText);
            double temperatura = Double.parseDouble(temperaturaText);
            double calidad = Double.parseDouble(calidadText);
            
            Dispositivo dispositivo = new Dispositivo(nombre, seleccionArea, consumo, temperatura, calidad, true);
            guardarDispositivo(dispositivo);
            actualizarArea(nombre, seleccionArea, consumo, temperatura, calidad);
            
            
            cerrarVentana(event);
        } catch (NumberFormatException e) {
            labelAddDisp.setText("Error en el formato del número: " + e.getMessage());
        }
    }

    private void guardarDispositivo(Dispositivo dispositivo) {
        JsonArray jsonArray;
        try (Reader reader = new FileReader("Dispositivos.json")) {
            jsonArray = new Gson().fromJson(reader, JsonArray.class);
            if (jsonArray == null) {
                jsonArray = new JsonArray();
            }
        } catch (IOException e) {
            jsonArray = new JsonArray();
        }

        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("nombre", dispositivo.getNombre());
        jsonObject.addProperty("area", dispositivo.getArea());
        jsonObject.addProperty("consumo", dispositivo.getConsumo());
        jsonObject.addProperty("temperatura", dispositivo.getTemperatura());
        jsonObject.addProperty("calidadAire", dispositivo.getCalidadaire());
        jsonObject.addProperty("encendido", dispositivo.getEncendido());

        jsonArray.add(jsonObject);

        try (Writer writer = new FileWriter("Dispositivos.json")) {
            new GsonBuilder().setPrettyPrinting().create().toJson(jsonArray, writer);
        } catch (IOException e) {
            labelAddDisp.setText("Error al guardar el dispositivo: " + e.getMessage());
        }
    }

    private void actualizarArea(String nombre, String nombreArea, double consumoAdicional, double temperaturaAdicional, double calidadAdicional) {
        if (nombreArea == null || nombreArea.isEmpty()) {
            labelAddDisp.setText("El nombre de área no puede ser nulo o vacío.");
            return;
        }

        Vector<Areas> areas;
        try (Reader reader = new FileReader("Areas.json")) {
            Type tipoListaAreas = new TypeToken<Vector<Areas>>(){}.getType();
            areas = new Gson().fromJson(reader, tipoListaAreas);
        } catch (IOException e) {
            labelAddDisp.setText("Error al leer el archivo de áreas: " + e.getMessage());
            return;
        }

        for (Areas area : areas) {
            if (area.getNombre().equals(nombreArea)) {
                List<Dispositivo> dispositivos = area.getDispositivo();
                if (dispositivos == null) {
                    dispositivos = new ArrayList<>();
                    area.setDispositivo(dispositivos);
                }
                dispositivos.add(new Dispositivo(nombre, nombreArea, consumoAdicional, temperaturaAdicional, calidadAdicional, true));
                
                double consumoTotal = dispositivos.stream().mapToDouble(Dispositivo::getConsumo).sum();
                double temperaturaTotal = dispositivos.stream().mapToDouble(Dispositivo::getTemperatura).sum();
                double calidadTotal = dispositivos.stream().mapToDouble(Dispositivo::getCalidadaire).sum();

                area.setConsumoMedio(consumoTotal / dispositivos.size());
                area.setTemperatura(temperaturaTotal / dispositivos.size());
                area.setCalidadAire(calidadTotal / dispositivos.size());
                break;
            }
        }

        try (Writer writer = new FileWriter("Areas.json")) {
            new GsonBuilder().setPrettyPrinting().create().toJson(areas, writer);
        } catch (IOException e) {
            labelAddDisp.setText("Error al actualizar el área: " + e.getMessage());
        }
    }

    private void cerrarVentana(ActionEvent event) {
    	cargarListaAreas();
        Node source = (Node) event.getSource();
        stage = (Stage) source.getScene().getWindow();
        stage.close();
    }

    public void cargarListaAreas() {
        Vector<Areas> areas;
        try (Reader reader = new FileReader("Areas.json")) {
            Type tipoListaAreas = new TypeToken<Vector<Areas>>(){}.getType();
            areas = new Gson().fromJson(reader, tipoListaAreas);
            selectArea.getItems().clear();
            for (Areas area : areas) {
                selectArea.getItems().add(area.getNombre());
            }
        } catch (IOException e) {
            labelAddDisp.setText("Error al cargar las áreas: " + e.getMessage());
        }
    }
    
    
    //Funciones para actualizar las lista de ListView Dispositivos
    /*
    
    public void setLista() {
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
    	
    	
    }
    */
    
}