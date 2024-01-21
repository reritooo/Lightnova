package controlador;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import com.google.gson.Gson;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import pojo.Dispositivo;

import pojo.Areas;

public class controladorDatosArea {

    @FXML
    private Label labelNombreArea;

    @FXML
    private Label labelPropietarioArea;

    @FXML
    private Label labelNumDispArea;

    @FXML
    private Label labelConsumoArea;
    
    
    private static controladorDatosArea instancia;

    public static controladorDatosArea getInstancia() {
        return instancia;
    }

    
    public controladorDatosArea() {
        instancia = this; // Almacena la instancia actual en la variable estática
    }
    
    public void buscarArea(String nombreArea) {
    	try (Reader reader = new FileReader("Areas.json")) {
            Gson gson = new Gson();
            Areas[] areas = gson.fromJson(reader, Areas[].class);

            for (Areas area : areas) {
                if (area.getNombre().equals(nombreArea)) {
                    // Llama a la función que muestra los datos del objeto
                	
                    mostrarDatosArea(area);
                    return;
                     // Importante salir del bucle cuando se encuentra el dispositivo
                }
            }

            // Si llegamos aquí, significa que no se encontró el dispositivo
            System.out.println("Area no encontrada");
        } catch (IOException e) {
        	
            e.printStackTrace();
        }
    }
    
    // Función para mostrar los datos del dispositivo en las etiquetas
    public void mostrarDatosArea(Areas area) {
    	labelNombreArea.setText(area.getNombre());
    	labelPropietarioArea.setText(area.getPropietario());
    	labelNumDispArea.setText(String.valueOf(area.getNumeroElementos()));
    	labelConsumoArea.setText(String.valueOf(area.getConsumoMedio()));
    }
    
}
