package controlador;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.net.URL;
import java.util.ResourceBundle;

import com.google.gson.Gson;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import pojo.Areas;

public class controladorDatosArea implements Initializable{

    @FXML
    private Label labelNombreArea;

    @FXML
    private Label labelPropietarioArea;

    @FXML
    private Label labelNumDispArea;

    @FXML
    private Label labelConsumoArea;
    
    @FXML
    private BarChart<?, ?> graficoAreaConsumo;

    @FXML
    private BarChart<?, ?> graficoAreaTmp;

    @FXML
    private BarChart<?, ?> graficoAreaAire;
    
    private static controladorDatosArea instancia;

    public static controladorDatosArea getInstancia() {
        return instancia;
    }

    
    public controladorDatosArea() {
        instancia = this; // Almacena la instancia actual en la variable estática
    }
     
    
	private Stage stage;
	
	public void setStage(Stage stage) {
	    this.stage = stage;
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
    
    public void setGraficas() {
    	XYChart.Series series1 = new XYChart.Series<>();
    	XYChart.Series series2 = new XYChart.Series<>();
    	XYChart.Series series3 = new XYChart.Series<>();
    	
    	series1.setName("Consumo");
    	series2.setName("Calefaccion");
    	series3.setName("Calidad del aire");
    	
		try (Reader reader = new FileReader("Areas.json")) {
            Gson gson = new Gson();
            Areas[] areas = gson.fromJson(reader, Areas[].class);

            for (Areas area : areas) {
            	series1.getData().add(new XYChart.Data<>(area.getNombre(), area.getConsumoMedio()));
            	series2.getData().add(new XYChart.Data<>(area.getNombre(),area.getTemperatura()));
            	series3.getData().add(new XYChart.Data<>(area.getNombre(), area.getCalidadAire()));
            }
            graficoAreaConsumo.getData().addAll(series1,series2,series3);
            graficoAreaTmp.getData().addAll(series2);
            graficoAreaAire.getData().addAll(series3);
            
            
            return;

            // Si llegamos aquí, significa que no se encontró el dispositivo
           
        } catch (IOException e) {
        	
            e.printStackTrace();
        }
    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		setGraficas();
	}
    
}
