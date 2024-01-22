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
import javafx.scene.Node;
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

    @FXML	
    public ObservableList<String> updateList() {
        Vector<Areas> areas = new Vector<Areas>();

        try (Reader reader = new FileReader("Areas.json")) {
            Gson gson2 = new Gson();
            Type tipoListaAreas = new TypeToken<Vector<Areas>>(){}.getType();
            areas = gson2.fromJson(reader, tipoListaAreas);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Verificar si 'areas' es null
        if (areas == null) {
            areas = new Vector<Areas>(); // Inicializa 'areas' como una lista vacía si es null
        }

        // Creamos una lista a partir de la lista de Áreas
        ObservableList<String> nombresAreas = FXCollections.observableArrayList();
        for (Areas area2 : areas) {
            nombresAreas.add(area2.getNombre());
        }

        // Devolvemos el ObservableList
        Lista = nombresAreas;
        return Lista;
    }


    @FXML
    void updateListArea(ActionEvent event) {
        String nombre = inputNombreArea.getText();

        if (nombre.isEmpty()) {
            labelAdvise.setText("Debe rellenar correctamente los campos.");
        } else {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            JsonArray jsonArray;

            // Verificar la existencia del archivo
            File file = new File("Areas.json");
            if (file.exists() && file.isFile()) {
                try (Reader reader = new FileReader(file)) {
                    jsonArray = gson.fromJson(reader, JsonArray.class);
                    if (jsonArray == null) {
                        jsonArray = new JsonArray();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    labelAdvise.setText("Error al leer el archivo JSON: " + e.getMessage());
                    return;
                }
            } else {
                jsonArray = new JsonArray();
            }

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("nombre", nombre);

            jsonArray.add(jsonObject);

            try (FileWriter fileWriter = new FileWriter("Areas.json")) {
                fileWriter.write(gson.toJson(jsonArray));
                labelAdvise.setText("Registro exitoso. Archivo JSON guardado.");

                // Cerrar la ventana
                Node source = (Node) event.getSource();
                stage = (Stage) source.getScene().getWindow();
                stage.close();
            } catch (IOException e) {
                labelAdvise.setText("Error al guardar el archivo JSON: " + e.getMessage());
            }
        }
    }
}
