package bbdd;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MariaDB{
    static final String USER = "root";
    static final String PASS = "";
	
    //Esta funcion se va a encargar de buscar el usuario en la bd, y confirmar la contraseña
    //si todo va bien el valor int que devuelve es uno entre 1 y 3 que corresponde al rol
    //del usuario por lo cual dependiendo de este abrira una u otra ventana
	public int loginPrincipal(String email, String password) {
		Connection conn = null;
        Statement stmt = null;
        String sql;
        boolean encontrado = false;
        int user_id = 0;
        int resultadoRol;
        
        try {
            conn = DriverManager.getConnection("jdbc:mariadb://127.0.0.1:3307/pruebasproyecto", USER, PASS);
            //Primero extraemos el id del usuario que ha introducido
            encontrado = false;
            sql = "SELECT user_id FROM usuarios WHERE email =" + email + ";";
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            //Comprobacion de si existe el dato o no
            if(rs.next()) {
            	user_id = rs.getInt("user_id");
            }else{
            	return -1; //Devolvemos -1 si no esta registrado el usuario
            }
            
			rs.close();
			stmt.close();
			
			//Ahora buscamos la contraseña 
			String contrasenaCifrada = hashString(password);
			
            encontrado = false;
            sql = "SELECT rol FROM usuarios WHERE (SELECT user_id FROM contrasenas"
            		+ "WHERE contrasenaCifrada=" + contrasenaCifrada + ")"
            		+ "=" + String.valueOf(user_id);
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
			
            if(rs.next()) {
            	 resultadoRol = rs.getInt("rol");
            }else {
            	return -2; //Devolvemos -2 si la contraseña es incorrecta o ha ocurrido un error
            }
            rs.close();
            stmt.close();
			
			return resultadoRol; //Devolvemos el resultado equivalente al rol					
			
        } catch (SQLException se) {
            se.printStackTrace();
        }
          return -3; //Devolvemos -2 si ha habido algun otro fallo
	}

	
	
	
    // Método para hashear un string usando SHA-256
	//Usamos esta funcion cuando queramos hacer un login de cualquier usuario
    public static String hashString(String input) {
        try {
            // Crear instancia de MessageDigest con el algoritmo SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            
            // Convertir el string de entrada a bytes
            byte[] hashBytes = digest.digest(input.getBytes());

            // Convertir el arreglo de bytes a una representación hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte hashByte : hashBytes) {
                String hex = Integer.toHexString(0xff & hashByte);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            // Retornar la representación hexadecimal del hash
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            // Manejar la excepción en caso de que el algoritmo no esté disponible
            e.printStackTrace();
            return null; // O manejar el error de alguna otra manera
        }
    }


}
	
