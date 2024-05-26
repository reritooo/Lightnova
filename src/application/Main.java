package application;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import controlador.LoginControlador;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import pojo.UserInfo;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Declaración de la clase Main, que extiende la clase Application de JavaFX
public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		//NO BORRAR BAJO NINGUN CONCEPTO ESTE COMENTARIO
		
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/LoginGUI.fxml"));
			
			LoginControlador control = new LoginControlador();
			
			loader.setController(control);

			Parent root = loader.load();
			
			primaryStage.setScene(new Scene(root));
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
    static final String USER = "root";
    static final String PASS = "";
    
    private static UserInfo usuarioActual;

    public static void setUsuarioActual(UserInfo userInfo) {
        usuarioActual = userInfo;
    }

    public static UserInfo getUsuarioActual() {
        return usuarioActual;
    }

    
	//Estos es una prueba
	public static void main(String[] args) {
		//Descomentar esta linea

		launch(args);
		
        
        //System.out.println("Fin Codigo!");

	}
	
}	
