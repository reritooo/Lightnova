package controlador;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import com.jfoenix.controls.JFXComboBox;

import application.Main;
import bbdd.MariaDB;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pojo.Usuario;
import pojo.UserInfo;

public class controladorChat implements Initializable {

    @FXML
    private TextArea TxtAreaMensajes;

    @FXML
    private Button BtnSalir;

    @FXML
    private JFXComboBox<String> elegirUsuario;

    @FXML
    private TextField EditTextMensajes;

    @FXML
    private Button BtnEnviar;

    private MariaDB bbdd = new MariaDB();
    
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarUsuarios();
        elegirUsuario.setOnAction(event -> cargarMensajesAnteriores());
    }

    @FXML
    void enviarMensaje(ActionEvent event) {
        String mensaje = EditTextMensajes.getText();
        String usuarioReceptor = elegirUsuario.getSelectionModel().getSelectedItem();

        if (usuarioReceptor == null || mensaje == null || mensaje.trim().isEmpty()) {
            mostrarAlerta("Error", "Usuario o mensaje nulo.");
            return;
        }

        UserInfo usuarioActual = Main.getUsuarioActual();
        if (usuarioActual == null) {
            mostrarAlerta("Error", "Usuario actual no está definido.");
            return;
        }

        String usuarioEmisor = String.valueOf(usuarioActual.getUserId());
        bbdd.anadirMensaje(usuarioReceptor, mensaje, usuarioEmisor);

        TxtAreaMensajes.appendText(usuarioEmisor + " a " + usuarioReceptor + ": " + mensaje + "\n");
        EditTextMensajes.setText("");
    }

    @FXML
    void cerrarVentanaChat(ActionEvent event) {
        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        currentStage.close();
    }

    
    private void cargarUsuarios() {
        List<Usuario> usuarios = bbdd.cargarUsuariosPorTipo(); // Necesitas implementar este método en MariaDB
        for (Usuario usuario : usuarios) {
            elegirUsuario.getItems().add(usuario.getUsuario());
        }
    }

    private void cargarMensajesAnteriores() {
        UserInfo usuarioActual = Main.getUsuarioActual();
        if (usuarioActual == null) {
            mostrarAlerta("Error", "Usuario actual no está definido.");
            return;
        }

        String usuarioReceptor = elegirUsuario.getSelectionModel().getSelectedItem();
        if (usuarioReceptor == null) {
            return;
        }

        List<String> mensajes = bbdd.obtenerMensajes(String.valueOf(usuarioActual.getUserId()), usuarioReceptor);
        for (String mensaje : mensajes) {
            TxtAreaMensajes.appendText(mensaje + "\n");
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}


