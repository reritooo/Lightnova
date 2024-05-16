package controlador;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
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
import bbdd.MariaDB;

public class LoginControlador {
	
	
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
    
    private void verificarTipoUsuarioPorEmail(String email, String password, ActionEvent event) throws IOException {
        /*
    	Gson gson = new Gson();
        JsonArray jsonArrayUsuario;
        JsonArray jsonArrayAdmin;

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
                        abrirVentanaAdmin(admin, event);
                        return;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        */
        MariaDB mariadb = new MariaDB();
    	
        int resultado = mariadb.loginPrincipal(email, password);
        
        if(resultado == 1) {
        	abrirVentanaAdmin(event); //Abre la ventana de Administrador
        }else if( resultado == 2) { //Abre la ventana de Usuario-Propietario
        	abrirVentanaMain(event); //LINEA ORIGINAL
        	//abrirVentanaAdmin(event); //Esta linea es solo para probar
        }else if(resultado == 3) { //Abrir la venta de Usuario-Inquilino
        	abrirVentanaMain(event); //LINEA ORIGINAL
        	//abrirVentanaAdmin(event); // ESTA linea es solo para probar
        }else {
        	lblMensaje.setText("Credenciales incorrectas.");
        }
        
        //lblMensaje.setText("Credenciales incorrectas.");
    }
    
    private void abrirVentanaMain(ActionEvent event) throws IOException {
    	FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaUsuario.fxml"));
        controladorVistaPrincipal controlVistaPrincipal = new controladorVistaPrincipal();
        loader.setController(controlVistaPrincipal);
        Parent root = loader.load();
        
        //controlVistaPrincipal.setDatosUsuario(usuario);
        
        Node source = (Node) event.getSource();
        stage = (Stage) source.getScene().getWindow();
        stage.close();
        

        Stage nuevaStage = new Stage();
        nuevaStage.setScene(new Scene(root));
        
        //Funcion que detecta cuando la ventana se cierra
        nuevaStage.setOnCloseRequest(closeEvent -> {
        	
            // Puedes realizar acciones adicionales antes de que la ventana principal se cierre
        });
        
        nuevaStage.show();
        controlVistaPrincipal.setStage(nuevaStage);
    }
    
    @FXML
    void abrirVentanaRegister(MouseEvent event) throws IOException {
    	 FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/RegisterGUI.fxml"));
         RegisterControlador controlRegister = new RegisterControlador();
         loader.setController(controlRegister);
         Parent root = loader.load();

         Node source = (Node) event.getSource();
         stage = (Stage) source.getScene().getWindow();
         stage.close();

         Stage nuevaStage = new Stage();
         nuevaStage.setScene(new Scene(root));
         nuevaStage.show();
         controlRegister.setStage(nuevaStage);
    }

    private void abrirVentanaAdmin(ActionEvent event) throws IOException {
    	 FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/AdminGUI.fxml"));
         AdminControlador controlAdmin = new AdminControlador();
         loader.setController(controlAdmin);
         Parent root = loader.load();
         
         //controlAdmin.setDatosAdmin(admin);

         Node source = (Node) event.getSource();
         stage = (Stage) source.getScene().getWindow();
         stage.close();

         Stage nuevaStage = new Stage();
         nuevaStage.setScene(new Scene(root));
         nuevaStage.show();
         controlAdmin.setStage(nuevaStage);
    }
    @FXML
    void btnEntrarClicked(ActionEvent event) throws IOException {
        String email = EditTextEmail.getText();
        String password = EditTextPassword.getText();
        
        if (email.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Por favor, rellene todos los campos.");
        } else {
            verificarTipoUsuarioPorEmail(email, password, event);
        }
    }    
    //NUEVO -- SQL

    
    




}
