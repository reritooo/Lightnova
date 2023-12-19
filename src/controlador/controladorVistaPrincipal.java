package controlador;
import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class controladorVistaPrincipal {

    @FXML 
    public ListView<String> dispositivosLista;

    @FXML
    private JFXButton shutdownButton;

    @FXML
    private JFXButton lowModeButton;

    @FXML
    private JFXButton addDispButton;

    @FXML
    private JFXButton addAreaButton;

    @FXML
    private JFXButton masInfoButton;

    @FXML
    private JFXButton updateButton;

    @FXML
    public ListView<String> areasLista;
    
    private Stage stage;
    
    @FXML
	private LoginControlador loginControlador;
    
    public void setLoginControlador(LoginControlador loginControlador){
		this.loginControlador = loginControlador;
	}
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public Stage getStage() {
        return stage;
    }

    @FXML
    void addArea(ActionEvent event) {
    	try {
    		FXMLLoader loaderAddArea = new FXMLLoader(getClass().getResource("/application/PantallaAddArea.fxml"));
    		
    		controladorVistaAddArea controladorAddArea = new controladorVistaAddArea();
    		loaderAddArea.setController(controladorAddArea);
    		
    		Parent vistaAddArea = loaderAddArea.load();
    		
    		
    		Stage stageAddArea = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageAddArea.initModality(Modality.WINDOW_MODAL);
    		stageAddArea.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageAddArea.setScene(new Scene(vistaAddArea));
    		stageAddArea.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}

    }

    //Al pulsar el boton Añadir Dispositivo, nos despliega una nueva pantalla, con varios TextField
    @FXML
    void addDisp(ActionEvent event) {
    	try {
    		FXMLLoader loaderAddDisp = new FXMLLoader(getClass().getResource("/application/PantallaAddDisp.fxml"));
    		
    		controladorVistaAddDisp controladorAddDisp = new controladorVistaAddDisp();
    		loaderAddDisp.setController(controladorAddDisp);
    		
    		Parent vistaAddDisp = loaderAddDisp.load();
    		
    		
    		
    		Stage stageAddDisp = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageAddDisp.initModality(Modality.WINDOW_MODAL);
    		stageAddDisp.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageAddDisp.setScene(new Scene(vistaAddDisp));
    		stageAddDisp.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }

    @FXML
    void lowModeSystem(ActionEvent event) {
    	try {
    		FXMLLoader loaderBajoConsumo = new FXMLLoader(getClass().getResource("/application/PantallaLowMode.fxml"));
    		
    		controladorLowMode controladorBajoConsumo = new controladorLowMode();
    		loaderBajoConsumo.setController(controladorBajoConsumo);
    		
    		Parent vistaBajoConsumo = loaderBajoConsumo.load();
    		
    		
    		Stage stageBajoConsumo = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageBajoConsumo.initModality(Modality.WINDOW_MODAL);
    		stageBajoConsumo.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageBajoConsumo.setScene(new Scene(vistaBajoConsumo));
    		stageBajoConsumo.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }

    @FXML
    void masInfo(ActionEvent event) {
    	try {
    		FXMLLoader loaderMasInfo = new FXMLLoader(getClass().getResource("/application/PantallaMasInfo.fxml"));
    		
    		controladorMasInfo controladorMasInfo = new controladorMasInfo();
    		loaderMasInfo.setController(controladorMasInfo);
    		
    		Parent vistaMasInfo = loaderMasInfo.load();
    		
    		
    		Stage stageMasInfo = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageMasInfo.initModality(Modality.WINDOW_MODAL);
    		stageMasInfo.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageMasInfo.setScene(new Scene(vistaMasInfo));
    		stageMasInfo.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}

    }

    @FXML
    void shutdownSystem(ActionEvent event) {
    	try {
    		FXMLLoader loaderApagarSistema = new FXMLLoader(getClass().getResource("/application/PantallaApagarSistema.fxml"));
    		
    		controladorApagarSistema controladorApagarSistema = new controladorApagarSistema();
    		loaderApagarSistema.setController(controladorApagarSistema);
    		
    		Parent vistaApagarSistema = loaderApagarSistema.load();
    		
    		
    		
    		Stage stageApagarSistema = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageApagarSistema.initModality(Modality.WINDOW_MODAL);
    		stageApagarSistema.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageApagarSistema.setScene(new Scene(vistaApagarSistema));
    		stageApagarSistema.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }

    @FXML
    void updateSystem(ActionEvent event) {
    	try {
    		FXMLLoader loaderActualizarApp = new FXMLLoader(getClass().getResource("/application/PantallaActualizarApp.fxml"));
    		
    		controladorActualizarApp controladorActualizarApp = new controladorActualizarApp();
    		loaderActualizarApp.setController(controladorActualizarApp);
    		
    		Parent vistaActualizarApp = loaderActualizarApp.load();
    		
    		
    		
    		Stage stageActualizarApp = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageActualizarApp.initModality(Modality.WINDOW_MODAL);
    		stageActualizarApp.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageActualizarApp.setScene(new Scene(vistaActualizarApp));
    		stageActualizarApp.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    //Metodo para agregar elementos a la ListView de Dispositivos
    public void setListaDisp(String item) {
    	dispositivosLista.getItems().add(item);
    }
    
    																																																				

}
