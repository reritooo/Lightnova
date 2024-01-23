package controlador;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.net.URL;
import java.util.ResourceBundle;

import com.google.gson.Gson;
import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;
import pojo.Dispositivo;

/*
public class controladorDatosDisp implements Initializable {
	
	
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
    
	private Stage stage;
	
	public void setStage(Stage stage) {
	    this.stage = stage;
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
	
	

    @FXML
    private BarChart<?, ?> graficoDisp;
    
    @FXML
    private BarChart<?, ?> graficoAire;

    @FXML
    private BarChart<?, ?> graficoTmp;
    
	private Stage stage;
	
	public void setStage(Stage stage) {
	    this.stage = stage;
	}
	

    @FXML
    private JFXButton volverButton;

    

    @FXML
    void cargarPantallaUsuario(ActionEvent event) {
		
    }
    
    public void setGrafica() {
    	XYChart.Series series1 = new XYChart.Series<>();
    	series1.setName("Consumo Total");
    	
		try (Reader reader = new FileReader("Dispositivos.json")) {
            Gson gson = new Gson();
            Dispositivo[] dispositivos = gson.fromJson(reader, Dispositivo[].class);
            
            
            Double consumoTotal = 0.0;
            for (Dispositivo dispositivo: dispositivos) {
            	consumoTotal = consumoTotal + dispositivo.getConsumo();
            }

            series1.getData().add(new XYChart.Data<>("Consumo Total", consumoTotal));
            graficoDisp.getData().addAll(series1);
            System.out.println();
            return;

            // Si llegamos aquí, significa que no se encontró el dispositivo
           
        } catch (IOException e) {
        	
            e.printStackTrace();
        }
    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		setGrafica();
	}

}

*/

public class controladorDatosDisp {

    @FXML
    private JFXButton volverButton;

    @FXML
    void cargarPantallaUsuario(ActionEvent event) {

    }

	public void setStage(Stage primaryStage) {
		// TODO Auto-generated method stub
		
	}

}