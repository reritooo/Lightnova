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
    private BarChart<?, ?> graficoAreaConsumo;

    @FXML
    private BarChart<?, ?> graficoAreaTmp;

    @FXML
    private BarChart<?, ?> graficoAreaAire;
    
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
	
	//Crear Lista Areas
	public List<Casa> casasList = new ArrayList<>() ;

	public List<Areas> areasList = new ArrayList<>();
    
    public List<Dispositivo> dispositivosList = new ArrayList<>();


	//Creamos Listas Datos
	List<Double> listaConsumo = new ArrayList<>();
	List<Double> listaCalidadAire = new ArrayList<>();
	List<Double> listaTemperatura= new ArrayList<>();

	private Usuario usuario;

	private Usuario datosUsuario;
	

	
	
    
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
    	labelConsumoArea.setText(String.valueOf(area.getConsumoMedio()));
    }
    
    public void actualizarGraficas() {
        
        XYChart.Series series1 = new XYChart.Series<>();
        XYChart.Series series2 = new XYChart.Series<>();
        XYChart.Series series3 = new XYChart.Series<>();

        series1.setName("Consumo");
        series2.setName("Temperatura");
        series3.setName("Calidad del aire");
        
        
        for (Areas area : areasList) {
            series1.getData().add(new XYChart.Data<>(area.getNombre(), area.getConsumoMedio()));
            series3.getData().add(new XYChart.Data<>(area.getNombre(), area.getCalidadAire()));
            series2.getData().add(new XYChart.Data<>(area.getNombre(), area.getTemperatura()));
        }
        
        


        graficoAreaConsumo.getData().add(series1);
        graficoAreaTmp.getData().add(series2);
        graficoAreaAire.getData().add(series3);
    }
    


	public void abrirSetDatos(Usuario datosUsuario) {
        this.usuario = datosUsuario;
        // Suponiendo que el nombre del usuario se guarda en la clave "nombre" en el JSON

        List<Casa> casasList1 = usuario.getCasa();
        
        List<Areas> areasList1 = null;
        List<Dispositivo> dispositivosList1 = null;
		for (Casa casa : casasList1) {
            areasList1 = casa.getAreas();
            // Iterar sobre las áreas y obtener los dispositivos
            for (Areas areas : areasList1) {
                 dispositivosList1 = areas.getDispositivo();
                // Aquí puedes hacer lo que necesites con la lista de dispositivos
                for (Dispositivo dispositivo : dispositivosList1) {
                    
                }                
            }           
        }
        
        this.areasList = areasList1;
        this.casasList = casasList1;
        this.dispositivosList = dispositivosList1;
        
        System.out.println(casasList);
    }


	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
        
		System.out.println(casasList);
		
		//actualizarGraficas();
		//setGraficas();
	}
    
}
