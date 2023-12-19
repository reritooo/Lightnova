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
	private JFXTextField EditTextUsuario;
	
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

    @FXML
    void abrirVentanaLoginAdmin(MouseEvent event) {
        try {
        	//Elegimos la ventana a cargar y le pasamos la funcionalidad al nuevo controlador de la ventana
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/AdminLoginGUI.fxml"));
            AdminLoginControlador controlAdminLogin = new AdminLoginControlador();
            loader.setController(controlAdminLogin);
            controlAdminLogin.setLoginControlador(this);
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
            nuevaStage.show();
            controlAdminLogin.setStage(nuevaStage);
            //Aqui termina la carga de la ventana

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    void abrirVentanaMain(ActionEvent event) {
        String usuario = EditTextUsuario.getText();
        String password = EditTextPassword.getText();

        if (usuario.isEmpty() || password.isEmpty() || password.length() < 6) {
            lblMensaje.setText("Introduzca todos los datos y asegúrese de que la contraseña tenga al menos 6 caracteres.");
        } else {
            try {
                // Leer el archivo JSON
                File file = new File("Usuario.json");
                if (!file.exists() || !file.isFile()) {
                    lblMensaje.setText("Error: El archivo Usuario.json no existe o no es un archivo válido.");
                    return;
                }

                Gson gson = new GsonBuilder().create();
                JsonArray jsonArray = gson.fromJson(new FileReader(file), JsonArray.class);

                if (jsonArray == null) {
                    lblMensaje.setText("Error al leer el archivo JSON.");
                    return;
                }

                // Verificar credenciales
                for (JsonElement jsonElement : jsonArray) {
                    JsonObject jsonObject = jsonElement.getAsJsonObject();
                    String storedUsuario = jsonObject.get("usuario").getAsString();
                    String storedPassword = jsonObject.get("password").getAsString();

                    if (usuario.equals(storedUsuario) && password.equals(storedPassword)) {
                        // Credenciales válidas
                        lblMensaje.setText("Inicio de sesión exitoso.");

                        // Cargar la ventana principal o realizar otras acciones necesarias
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaUsuario.fxml"));
                        controladorVistaPrincipal controlPantallaUsuario = new controladorVistaPrincipal();
                        loader.setController(controlPantallaUsuario);
                        controlPantallaUsuario.setLoginControlador(this);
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
                        nuevaStage.show();
                        controlPantallaUsuario.setStage(nuevaStage);

                        return;
                    }
                }
                // Credenciales inválidas
                lblMensaje.setText("Credenciales incorrectas. Inténtelo de nuevo.");

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
