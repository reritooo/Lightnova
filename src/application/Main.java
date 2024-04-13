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
    
	//Estos es una prueba
	public static void main(String[] args) {
		//Descomentar esta linea
		launch(args);
		/*
		System.out.println("prueba");
		Connection conn = null;
		Statement stmt = null;
		String sql;
		
		try {
			Class.forName("org.mariadb.jdbc.Driver");
			System.out.println("Connecting to a selected database...");
			
            conn = DriverManager.getConnection(
                    "jdbc:mariadb://127.0.0.1:3307/pruebasproyecto", USER, PASS);
            System.out.println("Connectado a la Base de Datos...");
            int numero = 1;
            
            sql = "SELECT * FROM usuarios";	
            sql = "SELECT username FROM usuarios where user_id =" + String.valueOf(numero);
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while(rs.next()) {
            	int id = rs.getInt("user_id");
            	String email = rs.getString("email");
            	String nombre = rs.getString("nombre");
            	String apellido = rs.getString("apellido");
            	String username = rs.getString("username");
            	
				System.out.print( "ID = " + id );
				System.out.print( t", email = " + email );
				System.out.print( ", nombre = " + nombre);
				System.out.println( ", apellido= " + apellido );
				System.out.println(", username= " + username);
				
            }
            
            if(rs.next()) {
            	String username = rs.getString("username");
            	System.out.println(username);
            }else {
            	System.out.println("No hay datos");
            }
            
            rs.close();
            stmt.close();
		}catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    conn.close();
                }
            } catch (SQLException se) {
            }// do nothing
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }//end finally try
        }//end try
        */
       //System.out.println("Fin Codigo!");
	}
	
}	
