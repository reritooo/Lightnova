package controlador;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import pojo.Areas;
import pojo.Casa;
import pojo.Dispositivo;
import pojo.Usuario;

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
    private BarChart<String, Double> graficoAreaConsumo;

    @FXML
    private BarChart<String, Double> graficoAreaTmp;

    @FXML
    private BarChart<String, Double> graficoAreaAire;
    
    private static controladorDatosArea instancia;
    

    

    @FXML
    private Label milabel;
    
    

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
	
	//Crear Lista Area
	List<Dispositivo> dispositivosList;
	List<Areas> areasList;
	
	public void pasarDatos(List<Dispositivo> disps, List<Areas> areas) {
		this.dispositivosList = disps;
		this.areasList = areas;
		
        XYChart.Series<String,Double> series1 = new XYChart.Series();
        XYChart.Series<String,Double>  series2 = new XYChart.Series();
        XYChart.Series<String,Double>  series3 = new XYChart.Series();

        series1.setName("Consumo");
        series2.setName("Temperatura");
        series3.setName("Calidad del aire");
         /*
        series1.getData().add(new XYChart.Data(nombreArea, consumoMedio));
        series3.getData().add(new XYChart.Data(nombreArea, temperatura));
        series2.getData().add(new XYChart.Data(nombreArea, temperatura));
        */
        
        for(Areas area: areasList) {
        	series1.getData().add(new XYChart.Data(area.getNombre(), area.getConsumoMedio()));
        	series2.getData().add(new XYChart.Data(area.getNombre(), area.getTemperatura()));
        	series3.getData().add(new XYChart.Data(area.getNombre(), area.getCalidadAire()));
        }
        
        graficoAreaConsumo.getData().add(series1);
        graficoAreaTmp.getData().add(series2);
        graficoAreaAire.getData().add(series3);
     

	}
	



	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
        
		//System.out.println(casasList);
		
		//actualizarGraficas();
		//setGraficas();
	}
    
}
