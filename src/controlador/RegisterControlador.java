package controlador;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.jfoenix.controls.JFXPasswordField;
import com.jfoenix.controls.JFXTextField;

import bbdd.MariaDB;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import pojo.Usuario;

public class RegisterControlador {

    @FXML
    private Button btnRegistrar;

    @FXML
    private JFXTextField EditTextNombre;

    @FXML
    private JFXTextField EditTextUsuario;

    @FXML
    private JFXTextField EditTextApellido;

    @FXML
    private JFXPasswordField EditTextPassword;
    
    @FXML
    private JFXTextField EditTextEmail;

    @FXML
    private Label lblMensaje;

    private Stage stage;

    private LoginControlador loginControlador;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setLoginControlador(LoginControlador loginControlador) {
        this.loginControlador = loginControlador;
    }

    @FXML
    void abrirVentanaLogin(ActionEvent event) throws IOException {
    	/*
        String nombre = EditTextNombre.getText();
        String apellido = EditTextApellido.getText();
        String usuario = EditTextUsuario.getText();
        String password = EditTextPassword.getText();
        String email = EditTextEmail.getText();

        if (nombre.isEmpty() || usuario.isEmpty() || apellido.isEmpty() || password.isEmpty() || password.length() < 6 || email.isEmpty()) {
            lblMensaje.setText("Todos los campos deben estar llenos y la contraseña debe tener más de 6 caracteres.");
        } else {
            try {
                Usuario user = new Usuario();
                user.setNombre(nombre);
                user.setApellido(apellido);
                user.setUsuario(usuario);
                user.setPassword(password);
                user.setEmail(email);

                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                JsonArray jsonArrayUsuario = new JsonArray();
                JsonArray jsonArrayAdmin = new JsonArray();

                // Leer Usuario.json
                try {
                    File fileUsuario = new File("Usuario.json");
                    if (fileUsuario.exists() && fileUsuario.isFile()) {
                        jsonArrayUsuario = gson.fromJson(new FileReader(fileUsuario), JsonArray.class);
                        if (jsonArrayUsuario == null) {
                            jsonArrayUsuario = new JsonArray();
                        }
                    }
                } catch (IOException e) {
                    lblMensaje.setText("Error al leer el archivo Usuario.json: " + e.getMessage());
                    return; // Salir si hay un error
                }

                // Leer Admin.json
                try {
                    File fileAdmin = new File("Admin.json");
                    if (fileAdmin.exists() && fileAdmin.isFile()) {
                        jsonArrayAdmin = gson.fromJson(new FileReader(fileAdmin), JsonArray.class);
                        if (jsonArrayAdmin == null) {
                            jsonArrayAdmin = new JsonArray();
                        }
                    }
                } catch (IOException e) {
                    lblMensaje.setText("Error al leer el archivo Admin.json: " + e.getMessage());
                    return; // Salir si hay un error
                }

                // Verificar si el email ya existe
                boolean emailExists = false;
                for (int i = 0; i < jsonArrayUsuario.size(); i++) {
                    JsonObject existingUser = jsonArrayUsuario.get(i).getAsJsonObject();
                    if (existingUser.get("email").getAsString().equals(email)) {
                        emailExists = true;
                        break;
                    }
                }
                for (int i = 0; i < jsonArrayAdmin.size() && !emailExists; i++) {
                    JsonObject existingAdmin = jsonArrayAdmin.get(i).getAsJsonObject();
                    if (existingAdmin.get("email").getAsString().equals(email)) {
                        emailExists = true;
                        break;
                    }
                }

                if (!emailExists) {
                    JsonObject nuevoUsuarioJson = new JsonObject();
                    nuevoUsuarioJson.addProperty("nombre", user.getNombre());
                    nuevoUsuarioJson.addProperty("apellido", user.getApellido());
                    nuevoUsuarioJson.addProperty("usuario", user.getUsuario());
                    nuevoUsuarioJson.addProperty("password", user.getPassword());
                    nuevoUsuarioJson.addProperty("email", user.getEmail());

                    jsonArrayUsuario.add(nuevoUsuarioJson);

                    try (FileWriter fileWriter = new FileWriter("Usuario.json")) {
                        fileWriter.write(gson.toJson(jsonArrayUsuario));
                        lblMensaje.setText("Registro exitoso. Archivo JSON guardado correctamente.");
                    } catch (IOException e) {
                        lblMensaje.setText("Error al guardar en Usuario.json: " + e.getMessage());
                        return;
                    }

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/LoginGUI.fxml"));
                    loader.setController(loginControlador);
                    Parent root = loader.load();
                    loginControlador.setStage(new Stage());
                    stage.close();
                    loginControlador.getStage().setScene(new Scene(root));
                    loginControlador.getStage().show();
                } else {
                    lblMensaje.setText("Ya existe una cuenta con ese email.");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        */
        String nombre = EditTextNombre.getText();
        String apellido = EditTextApellido.getText();
        String usuario = EditTextUsuario.getText();
        String password = EditTextPassword.getText();
        String email = EditTextEmail.getText();
    	
    	 MariaDB mariadb = new MariaDB();
    	 boolean registroCorrecto = mariadb.registrarUsuario(email, nombre, apellido, password, usuario);
    	 //boolean registroCorrecto = true;
    	 if(registroCorrecto) {
    		 lblMensaje.setText("Registro exitoso. Usuario guardado correctamente.");
    		 
             FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/LoginGUI.fxml"));
             LoginControlador loginControlador = new LoginControlador();
             loader.setController(loginControlador);
             Parent root = loader.load();
             
             Node source = (Node) event.getSource();
             stage = (Stage) source.getScene().getWindow();
             stage.close();
             
             
             Stage nuevaStage = new Stage();
             nuevaStage.setScene(new Scene(root));
             nuevaStage.show();
             loginControlador.setStage(nuevaStage);
    		 
    	 }else if(!registroCorrecto) {
    		 lblMensaje.setText("Ya existe una cuenta con ese email.");

    	 }else {
    		 lblMensaje.setText("Ha ocurrido un error, intentelo de nuevo.");
    	 }
    }   
}
