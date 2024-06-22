package controlador;

import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.XYChart.Series;
import javafx.scene.control.Label;
import pojo.*;
import bbdd.MariaDB;

public class controladorDatosAreaList implements Initializable{

    @FXML
    private BarChart<String,Float> graficoAreaConsumo;

    @FXML
    private BarChart<String,Float> graficoAreaTmp;

    @FXML
    private BarChart<String,Float>  graficoAreaAire;
    

    @FXML
    private Label labelNombreArea;

    
    //GRAFICAS ULTIMOS VALORES REGISTRADOS
    @FXML
    private BarChart<String, Float> graficoAreaConsumoUltimo;

    @FXML
    private BarChart<String, Float> graficoAreaTmpUltimo;

    @FXML
    private BarChart<String, Float> graficoAreaAireUltimo;
  
    
    List<Areas> areas;
    
    List<Dispositivo> dispositivos;
    
    float[] mediasArea = {0,0,0}; //TEMP, HUMEDAD, LUZ
    float[] ultimosValores = {0,0,0}; //TEMP, HUMEDAD, LUZ
    
    Double consumoMedio = null;
    Double calidadAire = null;
    Double temperatura= null;

    String nombreArea = null;
	public void buscarArea(String selectedItem, List<Areas> areasList, List<Dispositivo> dispList, float[] medias, float[] valores) {
		this.areas = areasList;
		this.dispositivos = dispList;
		this.nombreArea = selectedItem;
		this.mediasArea = medias;
		this.ultimosValores = valores;
		
		labelNombreArea.setText(nombreArea);
		
		for(Areas area: areasList) {
			if(area.getNombre().equals(selectedItem)) {
				this.consumoMedio = area.getConsumoMedio();
				this.calidadAire = area.getCalidadAire();
				this.temperatura = area.getTemperatura();
			}
		}
		
        XYChart.Series<String,Float> series1 = new Series<String, Float>();
        XYChart.Series<String,Float>  series2 = new Series<String, Float>();
        XYChart.Series<String,Float>  series3 = new Series<String, Float>();

        series1.setName("Humedad Media");
        series2.setName("Temperatura Media");
        series3.setName("Luminosidad Media");
           
        series1.getData().add(new XYChart.Data<String, Float>(nombreArea, mediasArea[1]));
        series2.getData().add(new XYChart.Data<String, Float>(nombreArea, mediasArea[0]));
        series3.getData().add(new XYChart.Data<String, Float>(nombreArea, mediasArea[2]));
        
        
        graficoAreaConsumo.getData().add(series1);
        graficoAreaTmp.getData().add(series2);
        graficoAreaAire.getData().add(series3);
        
        
        XYChart.Series<String,Float> series4 = new Series<String, Float>();
        XYChart.Series<String,Float>  series5 = new Series<String, Float>();
        XYChart.Series<String,Float>  series6 = new Series<String, Float>();

        series4.setName("Humedad");
        series5.setName("Temperatura");
        series6.setName("Luminosidad");
           
        series4.getData().add(new XYChart.Data<String, Float>(nombreArea, ultimosValores[1]));
        series5.getData().add(new XYChart.Data<String, Float>(nombreArea, ultimosValores[0]));
        series6.getData().add(new XYChart.Data<String, Float>(nombreArea, ultimosValores[2]));
        
        graficoAreaConsumoUltimo.getData().add(series4);
        graficoAreaTmpUltimo.getData().add(series5);
        graficoAreaAireUltimo.getData().add(series6);
        
     
	}
	
    public void actualizarGraficas() {
        

    }
    
 

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
		
		//actualizarGraficas();
	}
    
    

}
