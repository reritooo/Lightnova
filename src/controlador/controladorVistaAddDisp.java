package controlador;

import java.io.*;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Vector;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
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

public class controladorVistaAddDisp implements Initializable {

    @FXML private JFXTextField inputNombreDisp, inputConsumo, inputTemperatura, inputCalidad;
    @FXML private ChoiceBox<String> selectArea;
    @FXML private Label labelAddDisp;

    private Stage stage;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ListaAreas();
    }

    @FXML
    void updateListDisp(ActionEvent event) {
        String nombre = inputNombreDisp.getText();
        String consumoText = inputConsumo.getText();
        String seleccionArea = selectArea.getValue();
        String temperaturaText = inputTemperatura.getText();
        String calidadText = inputCalidad.getText();

        if(nombre.isEmpty() || consumoText.isEmpty() || seleccionArea == null) {
            labelAddDisp.setText("Debe rellenar todos los parametros");
            return;
        }

        try {
            Double consumo = Double.parseDouble(consumoText);
            Double temperatura = Double.parseDouble(temperaturaText);
            Double calidad = Double.parseDouble(calidadText);
            Dispositivo dispositivo = new Dispositivo(nombre, seleccionArea, consumo, temperatura, calidad, true);
            guardarDispositivo(dispositivo);
            actualizarArea(seleccionArea, consumo, temperatura, calidad);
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
        jsonObject.addProperty("encendido", dispositivo.getEncendido());

        jsonArray.add(jsonObject);

        try (Writer writer = new FileWriter("Dispositivos.json")) {
            new GsonBuilder().setPrettyPrinting().create().toJson(jsonArray, writer);
        } catch (IOException e) {
            labelAddDisp.setText("Error al guardar el dispositivo: " + e.getMessage());
        }
    }

    private void actualizarArea(String nombreArea, Double consumoAdicional, Double temperaturaAdicional, Double calidadAdicional) {
        if (nombreArea == null || nombreArea.isEmpty()) {
            labelAddDisp.setText("El nombre de área no puede ser nulo o vacío.");
            return;
        }
        
        if (consumoAdicional == null) {
            consumoAdicional = 0.0;
        }
        
        if (temperaturaAdicional == null) {
            temperaturaAdicional = 0.0;
        }
        
        if (calidadAdicional == null) {
            calidadAdicional = 0.0;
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
                area.setConsumoMedio(area.getConsumoMedio() + consumoAdicional);
                area.setTemperatura(area.getTemperatura() + temperaturaAdicional);
                area.setCalidadAire(area.getCalidadAire() + calidadAdicional);
            }
        }

        try (Writer writer = new FileWriter("Areas.json")) {
            new GsonBuilder().setPrettyPrinting().create().toJson(areas, writer);
        } catch (IOException e) {
            labelAddDisp.setText("Error al actualizar el área: " + e.getMessage());
        }
    }
    
    private void cerrarVentana(ActionEvent event) {
        Node source = (Node) event.getSource();
        stage = (Stage) source.getScene().getWindow();
        stage.close();
    }
    
    public void ListaAreas() {
        Vector<Areas> areas;
        try (Reader reader = new FileReader("Areas.json")) {
            Type tipoListaAreas = new TypeToken<Vector<Areas>>(){}.getType();
            areas = new Gson().fromJson(reader, tipoListaAreas);
            for (Areas area : areas) {
                selectArea.getItems().add(area.getNombre());
            }
        } catch (IOException e) {
            labelAddDisp.setText("Error al cargar las áreas: " + e.getMessage());
        }
    }
}
	