package controlador;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.jfoenix.controls.JFXPasswordField;
import com.jfoenix.controls.JFXTextField;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class LoginControlador {
	
	private String loggedUserNombreUsuario;
	
	@FXML
	private Label lblMensaje;
	
	@FXML
	private JFXTextField EditTextEmail;
	
	@FXML
	private JFXPasswordField EditTextPassword;
	
	@FXML
	private Button btnAccederAdmin;

    @FXML
    private Button btnEntrar;

    @FXML
    private Label LabelAccederAdmin;

    @FXML
    private Label LabelCrearCuenta;

    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }
    
    private void verificarTipoUsuarioPorEmail(String email, String password, ActionEvent event) {
        Gson gson = new Gson();
        JsonArray jsonArrayUsuario;
        JsonArray jsonArrayAdmin;

        // Leer Usuario.json
     // Leer Usuario.json
        try {
            File fileUsuario = new File("Usuario.json");
            if (fileUsuario.exists() && fileUsuario.isFile()) {
                jsonArrayUsuario = gson.fromJson(new FileReader(fileUsuario), JsonArray.class);
                for (JsonElement elemento : jsonArrayUsuario) {
                    JsonObject usuario = elemento.getAsJsonObject();
                    if (usuario.get("email").getAsString().equals(email) && usuario.get("password").getAsString().equals(password)) {
                        abrirVentanaMain(usuario, event);
                        return;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


        // Leer Admin.json
        try {
            File fileAdmin = new File("Admin.json");
            if (fileAdmin.exists() && fileAdmin.isFile()) {
                jsonArrayAdmin = gson.fromJson(new FileReader(fileAdmin), JsonArray.class);
                for (JsonElement elemento : jsonArrayAdmin) {
                    JsonObject admin = elemento.getAsJsonObject();
                    if (admin.get("email").getAsString().equals(email) && admin.get("password").getAsString().equals(password)) {
                        abrirVentanaLoginAdmin(admin, event);
                        return;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        lblMensaje.setText("Credenciales incorrectas.");
    }
    
    private void abrirVentanaMain(JsonObject usuario, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/VentanaPrincipalUsuario.fxml"));
            Parent root = loader.load();

            // Configurar el controlador para la ventana principal
            controladorVistaPrincipal controlador = loader.getController();
           // controlador.setDatosUsuario(usuario); // Pasar el JsonObject completo

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            lblMensaje.setText("Error al abrir la ventana principal del usuario.");
        }
    }




    @FXML
    void abrirVentanaRegister(MouseEvent event) {
    	 try {
    		    //Elegimos la ventana a cargar y le pasamos la funcionalidad al nuevo controlador de la ventana
    	        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/RegisterGUI.fxml"));
    	        RegisterControlador controlRegister = new RegisterControlador();
    	        loader.setController(controlRegister);
      	        controlRegister.setLoginControlador(this);
      	        Parent root = loader.load();
      	        //Aqui termina la eleccion de ventana y el nuevo controlador
      	        
      	        //Sirve pare cerrar la ventana anterior y te vale para abrir la ventana que nueva que estas abriendo
      	        Node source = (Node) event.getSource();
    	        stage = (Stage) source.getScene().getWindow();
    	        stage.close();
    	        //Aqui termina el cerrar las ventanas
    	        
    	        //Carga la nueva ventana
    	        Stage nuevaStage = new Stage();
    	        nuevaStage.setScene(new Scene(root));     
    	        controlRegister.setStage(nuevaStage);
    	        nuevaStage.show();
    	        //Aqui termina la carga de la ventana

    	        
    	 	} catch (IOException e) {
    	        e.printStackTrace();
    	    }
    }

    private void abrirVentanaLoginAdmin(JsonObject admin, ActionEvent event) {
        try {
            // Cargar la ventana de login para administradores
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/AdminGUI.fxml"));
            Parent root = loader.load();

            // Mostrar la ventana de login para administradores
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            lblMensaje.setText("Error al abrir la ventana de login para administradores.");
        }
    }

    @FXML
    void btnEntrarClicked(ActionEvent event) {
        String email = EditTextEmail.getText();
        String password = EditTextPassword.getText();

        if (email.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Por favor, rellene todos los campos.");
        } else {
            verificarTipoUsuarioPorEmail(email, password, event);
        }
    }

}
