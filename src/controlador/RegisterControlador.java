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

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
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
    void abrirVentanaLogin(ActionEvent event) {
        // Obtener los valores de los campos de texto y la contraseña
        String nombre = EditTextNombre.getText();
        String apellido = EditTextApellido.getText();
        String usuario = EditTextUsuario.getText();
        String password = EditTextPassword.getText();
        String email = EditTextEmail.getText();

        // Verificar que los campos no estén vacíos
        if (nombre.isEmpty() || usuario.isEmpty() || apellido.isEmpty() || password.isEmpty() || password.length() < 6 ||email.isEmpty()) {
            lblMensaje.setText("Todos los campos deben estar llenos y la contraseña + 6 caracteres.");
        } else {
            try {
                Usuario user = new Usuario();
                int contador = 1;
                int id = contador++;
                user.setId(id);
                user.setNombre(nombre);
                user.setApellido(apellido);
                user.setUsuario(usuario);
                user.setPassword(password);

                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                JsonArray jsonArray = new JsonArray();
                JsonObject jsonObject = new JsonObject();

                try {
                    File file = new File("Usuario.json");
                    if (file.exists() && file.isFile()) {
                        jsonArray = gson.fromJson(new FileReader(file), JsonArray.class);
                        if (jsonArray == null) {
                            jsonArray = new JsonArray();
                        }
                    } else {
                        lblMensaje.setText("Error: El archivo Usuario.json no existe o no es un archivo válido.");
                        return;  // Salir del método si el archivo no existe
                    }
                } catch (IOException e) {
                    jsonArray = new JsonArray();
                    lblMensaje.setText("Error al leer el archivo JSON: " + e.getMessage());
                }


                jsonObject.addProperty("id", user.getId());
                jsonObject.addProperty("nombre", user.getNombre());
                jsonObject.addProperty("apellido", user.getApellido());
                jsonObject.addProperty("usuario", user.getUsuario());
                jsonObject.addProperty("password", user.getPassword());

                jsonArray.add(jsonObject);

                try (FileWriter fileWriter = new FileWriter("Usuario.json")) {
                    fileWriter.write(gson.toJson(jsonArray));
                    lblMensaje.setText("Registro exitoso. Archivo JSON guardado correctamente.");
                } catch (Exception e) {
                    lblMensaje.setText("Error al guardar el archivo JSON: " + e.getMessage());
                }

                FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/LoginGUI.fxml"));
                loader.setController(loginControlador);
                Parent root = loader.load();
                loginControlador.setStage(new Stage());
                stage.close();
                loginControlador.getStage().setScene(new Scene(root));
                loginControlador.getStage().show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
