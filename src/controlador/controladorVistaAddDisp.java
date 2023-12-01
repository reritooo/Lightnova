package controlador;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;

public class controladorVistaAddDisp{

    @FXML
    private JFXTextField inputNombreDisp;

    @FXML
    private JFXTextField inputOwnerName;

    @FXML
    private JFXTextField inputAreaDisp;

    @FXML
    private JFXButton addNewDispButton;
    
    //Añadimos el parametro del objeto que queremos introducir a ListView
    //private String dispositivoNuevo;
    
    
    @FXML
    public void updateListDisp(ActionEvent event) {
    	
    	String dispositivoNuevo = inputNombreDisp.getText();
    	
    	FXMLLoader controladorVistaPrincipal = new FXMLLoader(getClass().getResource("PantallaUsuario.fxml"));
    	
    	controladorVistaPrincipal ControladorVistaPrincipal = controladorVistaPrincipal.getController();
    	ControladorVistaPrincipal.setListaDisp(dispositivoNuevo);
    	
    	//Esta parte cierra la ventana emergente
        Stage stage = (Stage) inputNombreDisp.getScene().getWindow();
        stage.close();
		
    	
    }

}

