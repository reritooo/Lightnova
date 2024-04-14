package bbdd;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import pojo.Areas;

public class MariaDB {
    static final String USER = "root";
    static final String PASS = "";
    static int userIdActual = -1;
    static int casaIdActual = -1;

    // Esta función se va a encargar de buscar el usuario en la bd y confirmar la contraseña.
    // Si todo va bien, el valor int que devuelve es uno entre 1 y 3 que corresponde al rol
    // del usuario, por lo cual, dependiendo de este, abrirá una u otra ventana.
    public int loginPrincipal(String email, String password) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int resultadoRol = -3; // Valor por defecto en caso de fallo
        
        try {
            conn = DriverManager.getConnection("jdbc:mariadb://127.0.0.1:3307/pruebasproyecto", USER, PASS);
            
            // Buscar el usuario por su email
            String sql = "SELECT user_id FROM usuarios WHERE email = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            rs = stmt.executeQuery();

            if (rs.next()) {
                int user_id = rs.getInt("user_id");
                userIdActual = user_id;
                casaIdActual = obtenerCasaID(user_id);
                
                rs.close();
                stmt.close();
                
                // Buscar la contraseña cifrada en la tabla contrasenas
                String contrasenaCifrada = hashString(password);
                sql = "SELECT u.rol FROM usuarios u JOIN contrasenas c ON u.user_id = c.user_id WHERE u.email = ? AND c.contrasenaCifrada = ?";
                stmt = conn.prepareStatement(sql);
                stmt.setString(1, email);
                stmt.setString(2, contrasenaCifrada);
                rs = stmt.executeQuery();




                if (rs.next()) {
                    resultadoRol = rs.getInt("rol");
                } else {
                    // La contraseña no coincide
                    resultadoRol = -2;
                }
            } else {
                // El usuario no está registrado
                resultadoRol = -1;
            }
        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return resultadoRol;
    }
    
    public static int obtenerCasaID(int userId){
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection("jdbc:mariadb://127.0.0.1:3307/pruebasproyecto", USER, PASS);
        	String sql = "SELECT casa_id FROM miembroscasa WHERE user_id =?";
        	stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            rs = stmt.executeQuery();
            
            if(rs.next()) {
        
	        	int resultado = rs.getInt("casa_id");
	        	return resultado;
        	
            }
        }
        	catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
		return -1;
        
    }
   
    
    //Funcion que agrega un inquilino a la base de datos
    public static void agregarInquilinoPrincipal(String nombre,String apellido,String email,String username){
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection("jdbc:mariadb://127.0.0.1:3307/pruebasproyecto", USER, PASS);
        	String sql = "INSERT INTO usuarios (email,nombre,apellido,rol,username) VALUES('"+email+"','"+nombre+"','"+apellido+"',"+3+",'"+username+"');";
        	stmt = conn.createStatement();
        	stmt.executeUpdate(sql);
        	
        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
    }
    
    //Funcion que pone todos los sensores de la casa que se esta manejando como encendidos
    public static void encenderSistema() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection("jdbc:mariadb://127.0.0.1:3307/pruebasproyecto", USER, PASS);
        	String sql = "UPDATE sensores JOIN areas ON sensores.area_id = areas.area_id SET sensores.encendido ="+1+" WHERE areas.casaAreas_id ="+casaIdActual+";";
        	stmt = conn.createStatement();
        	stmt.executeUpdate(sql);
        	
        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
    }
    
    //Funcion que pone todos los sensores de la casa que se esta manejando como apagados
    public static void apagarSistema() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection("jdbc:mariadb://127.0.0.1:3307/pruebasproyecto", USER, PASS);
        	String sql = "UPDATE sensores JOIN areas ON sensores.area_id = areas.area_id SET sensores.encendido ="+0+" WHERE areas.casaAreas_id ="+casaIdActual+";";
        	stmt = conn.createStatement();
        	stmt.executeUpdate(sql);
        	
        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
    }
    
    public static void activarBajoConsumo() {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection("jdbc:mariadb://127.0.0.1:3307/pruebasproyecto", USER, PASS);
        	String sql = "UPDATE datosAreas da\r\n"
        			+ "JOIN areas a ON da.areaDatos_id = a.area_id\r\n"
        			+ "JOIN casas c ON a.casaAreas_id = c.casa_id\r\n"
        			+ "SET da.consumo = da.consumo / 2\r\n"
        			+ "WHERE c.casa_id =?;";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, casaIdActual);
        	stmt.executeQuery();
        	
        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
    }
    
    public static void activarAltoConsumo(){
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection("jdbc:mariadb://127.0.0.1:3307/pruebasproyecto", USER, PASS);
        	String sql = "UPDATE datosAreas da\r\n"
        			+ "JOIN areas a ON da.areaDatos_id = a.area_id\r\n"
        			+ "JOIN casas c ON a.casaAreas_id = c.casa_id\r\n"
        			+ "SET da.consumo = da.consumo * 2\r\n"
        			+ "WHERE c.casa_id =?;";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, casaIdActual);
        	stmt.executeQuery();
        	
        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // Método para hashear un string usando SHA-256
    // Usamos esta función cuando queramos hacer un login de cualquier usuario.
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