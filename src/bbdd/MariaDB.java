package bbdd;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MariaDB {
    static final String USER = "root";
    static final String PASS = "";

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