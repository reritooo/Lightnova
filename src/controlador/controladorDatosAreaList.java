package controlador;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import pojo.Areas;

public class controladorDatosAreaList implements Initializable{

    @FXML
    private BarChart<String,Double> graficoAreaConsumo;

    @FXML
    private BarChart<String,Double> graficoAreaTmp;

    @FXML
    private BarChart<String,Double>  graficoAreaAire;
    

    @FXML
    private Label labelNombreArea;

    
    List<Areas> areas;
    
    
    Double consumoMedio = null;
    Double calidadAire = null;
    Double temperatura= null;

    String nombreArea = null;
	public void buscarArea(String selectedItem, List<Areas> areasList) {
		this.areas = areasList;
		this.nombreArea = selectedItem;
		
		labelNombreArea.setText(nombreArea);
		
		for(Areas area: areasList) {
			if(area.getNombre().equals(selectedItem)) {
				this.consumoMedio = area.getConsumoMedio();
				this.calidadAire = area.getCalidadAire();
				this.temperatura = area.getTemperatura();
			}
		}
		
        XYChart.Series<String,Double> series1 = new XYChart.Series();
        XYChart.Series<String,Double>  series2 = new XYChart.Series();
        XYChart.Series<String,Double>  series3 = new XYChart.Series();

        series1.setName("Consumo");
        series2.setName("Temperatura");
        series3.setName("Calidad del aire");
           
        series1.getData().add(new XYChart.Data(nombreArea, consumoMedio));
        series3.getData().add(new XYChart.Data(nombreArea, temperatura));
        series2.getData().add(new XYChart.Data(nombreArea, temperatura));
        
        
        graficoAreaConsumo.getData().add(series1);
        graficoAreaTmp.getData().add(series2);
        graficoAreaAire.getData().add(series3);
     
	}
	
    public void actualizarGraficas() {
        

    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
		
		//actualizarGraficas();
	}
    
    

}
