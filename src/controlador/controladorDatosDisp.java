package controlador;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import com.google.gson.Gson;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import pojo.Dispositivo;

public class controladorDatosDisp {

    @FXML
    private Label labelNombreDisp;

    @FXML
    private Label labelPropietarioDisp;

    @FXML
    private Label labelAreaDisp;

    @FXML
    private Label labelConsumoDisp;
    
    private static controladorDatosDisp instancia;

    public static controladorDatosDisp getInstancia() {
        return instancia;
    }

    
    public controladorDatosDisp() {
        instancia = this; // Almacena la instancia actual en la variable estática
    }
    
    // Función para buscar un Dispositivo según el nombre en el Json de Dispositivos
    public void buscarDispositivo(String nombreDispositivo) {
        try (Reader reader = new FileReader("Dispositivos.json")) {
            Gson gson = new Gson();
            Dispositivo[] dispositivos = gson.fromJson(reader, Dispositivo[].class);

            for (Dispositivo dispositivo : dispositivos) {
                if (dispositivo.getNombre().equals(nombreDispositivo)) {
                    // Llama a la función que muestra los datos del objeto
                	
                    mostrarDatosDispositivo(dispositivo);
                    return;
                     // Importante salir del bucle cuando se encuentra el dispositivo
                }
            }

            // Si llegamos aquí, significa que no se encontró el dispositivo
            System.out.println("Dispositivo no encontrado");
        } catch (IOException e) {
        	
            e.printStackTrace();
        }
    }

    // Función para mostrar los datos del dispositivo en las etiquetas
    public void mostrarDatosDispositivo(Dispositivo dispositivo) {
    	labelNombreDisp.setText(dispositivo.getNombre());
    	labelPropietarioDisp.setText(dispositivo.getPropietario());
    	labelAreaDisp.setText(dispositivo.getArea());
    	labelConsumoDisp.setText(String.valueOf(dispositivo.getConsumo()));
    }
    
	public void initData(String selectedItem) {
		// TODO Auto-generated method stub
		
	}

}