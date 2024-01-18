package controlador;

import java.text.DecimalFormat;
import java.text.ParsePosition;
import java.util.function.UnaryOperator;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextFormatter;
import javafx.stage.Stage;
import javafx.util.converter.DoubleStringConverter;

public class controladorVistaAddDisp {

    @FXML
    private JFXTextField inputNombreDisp;

    @FXML
    private JFXTextField inputOwnerName;

    @FXML
    private JFXTextField inputAreaDisp;

    @FXML
    private JFXButton addNewDispButton;
 
    @FXML
    private JFXTextField inputConsumo;
    
    private Stage stage;

    public Stage getStage() {
		return stage;
	}

	public void setStage(Stage stage) {
		this.stage = stage;
	}
	
	@FXML
    void initialize() {
        // Configuración del TextFormatter para permitir solo números double en inputConsumo
        DecimalFormat format = new DecimalFormat("#.0");
        UnaryOperator<TextFormatter.Change> filter = change -> {
            String newText = change.getControlNewText();
            ParsePosition parsePosition = new ParsePosition(0);
            try {
                Object value = format.parse(newText, parsePosition);

                if (value == null || parsePosition.getIndex() < newText.length()) {
                    return null;
                } else {
                    return change;
                }
            } catch (Exception e) {
                // Manejar la excepción aquí
                return null;
            }
        };

        TextFormatter<Double> textFormatter = new TextFormatter<>(new DoubleStringConverter(), 0.0, filter);
        inputConsumo.setTextFormatter(textFormatter);
    }

	@FXML
    void updateListDisp(ActionEvent event) {
    	//Obtener los valores de los campos de texto
		String nombre = inputNombreDisp.getText();
		String propietario = inputNombreDisp.getText();
		String area= inputNombreDisp.getText();
		Double consumo = Double.parseDouble(inputConsumo.getText());

    }

}



