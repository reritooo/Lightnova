package bbdd;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import pojo.Areas;
import pojo.Casa;
import pojo.Dispositivo;
import pojo.UserInfo;
import pojo.Usuario;


public class MariaDB {
	static final String DB_URL = "jdbc:mariadb://195.235.211.197:3306/piilightnova";
    static final String USER = "piilightnova";
    static final String PASS = "lightnova";
    public static int userIdActual = -1;
    public static int casaIdActual = -1;
    public static boolean bajoConsumoActivado = false;
    public static boolean sistemaApagado = false;

    // Esta función se va a encargar de buscar el usuario en la bd y confirmar la contraseña.
    // Si todo va bien, el valor int que devuelve es uno entre 1 y 3 que corresponde al rol
    // del usuario, por lo cual, dependiendo de este, abrirá una u otra ventana.
    public UserInfo loginPrincipal(String email, String password) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int resultadoRol = -3; // Valor por defecto en caso de fallo
        UserInfo usuarioInfo = null;
        
        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            
            // Buscar el usuario por su email
            String sql = "SELECT user_id FROM usuarios WHERE email = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            rs = stmt.executeQuery();

            if (rs.next()) {
                int user_id = rs.getInt("user_id");
                userIdActual = user_id;
                casaIdActual = obtenerCasaID(user_id);
                bajoConsumoActivado = bajoConsumoActivado();
                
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
                    usuarioInfo = new UserInfo(resultadoRol, user_id);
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

        return usuarioInfo;
    }
    
    public void anadirMensaje(String receptor, String mensaje, String emisor) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            String sql = "INSERT INTO mensajes (emisor, receptor, mensaje) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, emisor);
            stmt.setString(2, receptor);
            stmt.setString(3, mensaje);
            stmt.executeUpdate();

        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    public List<Usuario> cargarUsuariosPorTipo() {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Usuario> usuarios = new ArrayList<>();

        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            String sql = "SELECT usuario FROM usuarios";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                String usuario = rs.getString("usuario");
                usuarios.add(new Usuario());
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

        return usuarios;
    }
    
    public List<String> obtenerMensajes(String emisor, String receptor) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<String> mensajes = new ArrayList<>();

        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            String sql = "SELECT mensaje FROM mensajes WHERE (emisor = ? AND receptor = ?) OR (emisor = ? AND receptor = ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, emisor);
            stmt.setString(2, receptor);
            stmt.setString(3, receptor);
            stmt.setString(4, emisor);
            rs = stmt.executeQuery();

            while (rs.next()) {
                String mensaje = rs.getString("mensaje");
                mensajes.add(mensaje);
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

        return mensajes;
    }
    
    public static String getMensajes(int id_emisor, int id_receptor) {
    	String cadena = "";
    	Connection conn = null;
    	PreparedStatement stmt = null;
        ResultSet rs = null;
        String sql;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	sql = "SELECT * FROM mensajes WHERE id_usuario1= " + id_emisor + " AND id_usuario2= " + id_receptor + ";";
        	stmt = conn.prepareStatement(sql);
            stmt.setInt(1, casaIdActual);
            rs = stmt.executeQuery();
            while (rs.next()) {
				cadena = cadena + rs.getString("mensaje") + "\n";
			}
		} catch (Exception e) {
			
		}
    	
		return cadena;
    	
    }
    
    public static boolean registrarUsuario(String correo, String nombre, String apellido
    		, String password,String userName ) {
    	Connection conn = null;
    	Statement stmt = null;
    	Statement stmt2 = null;
    	ResultSet rs = null;
    	
    	try {
    		conn = DriverManager.getConnection(DB_URL, USER, PASS);
    		String sql = "SELECT email FROM usuarios WHERE email= '"+correo+"';";
    		stmt = conn.createStatement();
    		rs = stmt.executeQuery(sql);
    		
    		if(rs.next()) {
    			return false; //Devolvemos false, si ya hay un correo identico
    		}else {
    			try {
    				sql = "INSERT INTO usuarios (email,nombre,apellido,rol,username) VALUES('"+correo+"','"+nombre+"','"+apellido+"',"+2+",'"+userName+"');";
        			stmt2 = conn.createStatement();
        			stmt2.executeQuery(sql);
    			}catch (SQLException se) {
    	            se.printStackTrace();
    	        }
    			
    		}
    	}catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                if(guardarPassword(password,correo)); //Llamamos a la funcion que guarda la contraseña hasheada
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    	
		return true;
    	
    	
    }
    
    //Funcion para guardar las contraseñas al registrarse
    
    public static boolean guardarPassword(String password,String email){
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        String passwordCifrado = hashString(password);
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT user_id FROM usuarios WHERE email =?";
        	stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            rs = stmt.executeQuery();
            
            if(rs.next()) {
            	int user_id = rs.getInt("user_id"); //Recogemos el user_id asociado al correo
            	sql = "INSERT INTO contrasenas(user_id,contrasenaCifrada) Values('"+ user_id+"','"+passwordCifrado+"');" ;
            	stmt = conn.prepareStatement(sql);
            	stmt.executeQuery(sql);
            	
            }else {
            	return false; //Ocurrio un fallo
            }
 
        }catch (SQLException se) {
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
        
        return true;
    }
    
    //Revisamos si la variable bajoConsumo(controladorPrincipal) ya esta activada en la casa
    public static boolean bajoConsumoActivado() {
        Connection conn = null;
        PreparedStatement stmt = null;
        PreparedStatement stmt2 = null;
        ResultSet rs = null;
        ResultSet rs2 = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT area_id FROM areas WHERE casaAreas_id =?";
        	stmt = conn.prepareStatement(sql);
            stmt.setInt(1, casaIdActual);
            rs = stmt.executeQuery();
            
            if(rs.next()) {
            	int area_id = rs.getInt("area_id"); 
            	String sql2 = "SELECT BajoConsumo from datosareas WHERE areaDatos_id =?";
            	stmt2 = conn.prepareStatement(sql2);
            	stmt2.setInt(1, area_id);
            	rs2 = stmt2.executeQuery();
            	
            	if(rs2.next()) {
            		int encendidoComprobante = rs2.getInt("BajoConsumo");
            		if(encendidoComprobante == 0) {
            			return false; //Devolvemos false si esta apagado el bajoConsumo
            		}else {
            			return true; //Devolvemos true si esta encendido el bajoConsumo
            		}
            	}
            	
            }else {
            	return false; //Ocurrio un fallo
            }
 
        }catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                if (rs2 != null) rs.close();
                if (stmt2 != null) stmt.close();
                
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return true;
    }
    
    
    //Revisamos si la variable sistemaApagado(controladorPrincipal)
    public static boolean sistemaApagado() {
        Connection conn = null;
        PreparedStatement stmt = null;
        PreparedStatement stmt2 = null;
        ResultSet rs = null;
        ResultSet rs2 = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT area_id FROM areas WHERE casaAreas_id =?";
        	stmt = conn.prepareStatement(sql);
            stmt.setInt(1, casaIdActual);
            rs = stmt.executeQuery();
            
            if(rs.next()) {
            	int area_id = rs.getInt("area_id"); 
            	String sql2 = "SELECT encendido from sensores WHERE area_id =?";
            	stmt2 = conn.prepareStatement(sql2);
            	stmt2.setInt(1, area_id);
            	rs2 = stmt2.executeQuery();
            	
            	if(rs2.next()) {
            		int apagadoComprobante = rs2.getInt("encendido");
            		if(apagadoComprobante == 0) {
            			return true; //Devolvemos true si esta apagado 
            		}else {
            			return false; //Devolvemos false si esta encendido 
            		}
            	}
            	
            }else {
            	return false; //Ocurrio un fallo
            }
 
        }catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                if (rs2 != null) rs.close();
                if (stmt2 != null) stmt.close();
                
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return true;
    }
    
    public static int obtenerCasaID(int userId){
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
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
   
    
    //Funcion que agrega un inquilino a la base de datos -- MENU AGREGAR INQUILINO
    public static void agregarInquilinoPrincipal(String nombre,String apellido,String email,String username,String contraseña){
        Connection conn = null;
        Statement stmt = null;
        PreparedStatement stmt2 = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "INSERT INTO usuarios (email,nombre,apellido,rol,username) VALUES('"+email+"','"+nombre+"','"+apellido+"',"+3+",'"+username+"');";
        	stmt = conn.createStatement();
        	stmt.executeUpdate(sql);

        	guardarPassword(contraseña, email);
            
        	String sql2 = "SELECT user_id FROM usuarios WHERE email =?;";
        	stmt2 = conn.prepareStatement(sql2);
        	stmt2.setString(1, email);
        	rs = stmt2.executeQuery();
        	
        	if(rs.next()) {
        		int user_id = rs.getInt("user_id");
        		asociarUsuarioCasa(user_id, casaIdActual);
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
        
    }
    
    //Funcion que pone todos los sensores de la casa que se esta manejando como encendidos
    public static void encenderSistema() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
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
    
    public static void encenderSistemaAdmin() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "UPDATE sensores s\r\n"
        			+ "JOIN areas a ON s.area_id = a.area_id\r\n"
        			+ "JOIN casas c ON a.casaAreas_id = c.casa_id\r\n"
        			+ "JOIN miembroscasa mc ON c.casa_id = mc.casa_id\r\n"
        			+ "SET s.encendido = 1\r\n"
        			+ "WHERE mc.user_id =" + userIdActual +";";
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
    
    public static void apagarSistemaAdmin() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "UPDATE sensores s\r\n"
        			+ "JOIN areas a ON s.area_id = a.area_id\r\n"
        			+ "JOIN casas c ON a.casaAreas_id = c.casa_id\r\n"
        			+ "JOIN miembroscasa mc ON c.casa_id = mc.casa_id\r\n"
        			+ "SET s.encendido = 0\r\n"
        			+ "WHERE mc.user_id =" + userIdActual +";";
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
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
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
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "UPDATE datosareas da\r\n"
        			+ "JOIN areas a ON da.areaDatos_id = a.area_id\r\n"
        			+ "JOIN casas c ON a.casaAreas_id = c.casa_id\r\n"
        			+ "SET da.consumo = da.consumo / 2,da.BajoConsumo = 1\r\n"
        			+ "WHERE c.casa_id =?;";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, casaIdActual);
        	stmt.executeQuery();
        	bajoConsumoActivado = false;
        	
        	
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
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "UPDATE datosareas da\r\n"
        			+ "JOIN areas a ON da.areaDatos_id = a.area_id\r\n"
        			+ "JOIN casas c ON a.casaAreas_id = c.casa_id\r\n"
        			+ "SET da.consumo = da.consumo * 2,da.BajoConsumo = 0\r\n"
        			+ "WHERE c.casa_id =?;";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, casaIdActual);
        	stmt.executeQuery();
        	bajoConsumoActivado = true;;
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
    
    public String obtenerNombreAdmin(String email) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String nombre = null;
        
        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            
            // Consulta SQL para obtener los datos del administrador a partir del email
            String sql = "SELECT nombre FROM administradores WHERE email = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            rs = stmt.executeQuery();

            if (rs.next()) {
                // Obtener el nombre del administrador desde la consulta
                nombre = rs.getString("nombre");
            } else {
                System.out.println("No se encontró ningún administrador con el email dado");
            }
        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            // Cerrar las conexiones y recursos
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return nombre;
    }
    
    //Funcion que nos devuelve la lista de areas correspondientes al id de la casa
    public List<Areas> obtenerAreas() {
        List<Areas> areas = new ArrayList<>();
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = 	"SELECT a.area_id,a.nombreArea, da.consumo, da.humedad, da.temperatura, da.caaire\r\n"
             		+ "FROM areas a\r\n"
             		+ "JOIN datosareas da ON a.area_id = da.areaDatos_id\r\n"
             		+ "JOIN casas c ON a.casaAreas_id = c.casa_id\r\n"
             		+ "WHERE c.casa_id = ?;";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, casaIdActual);
        	rs = stmt.executeQuery();
            while (rs.next()) {
                Areas area = new Areas();
                area.setId(rs.getInt("area_id"));
                area.setNombre(rs.getString("nombreArea"));
                area.setConsumoMedio(rs.getFloat("consumo"));
                area.setTemperatura(rs.getFloat("temperatura"));
                area.setCalidadAire(rs.getFloat("caaire"));
                area.setHumedad(rs.getFloat("humedad"));
                // Añadir más campos según la estructura de tu tabla
                areas.add(area);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return areas;
    }
    
    //Metodo para el admin, sacar la lista de casa a las que esta asociado
    public List<Casa> Obtenercasas(){
    	List<Casa> casas = new ArrayList<>();
        
    	Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT casas.casa_id, casas.nombreCasa, casas.propietario\r\n"
        			+ "FROM casas\r\n"
        			+ "INNER JOIN miembroscasa ON casas.casa_id = miembroscasa.casa_id\r\n"
        			+ "WHERE miembroscasa.user_id = ?;";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, userIdActual);
        	rs = stmt.executeQuery();
            while (rs.next()) {
                Casa casa = new Casa();
                casa.setId(rs.getInt("casa_id"));
                casa.setNombre(rs.getString("nombreCasa"));
                casa.setPropietario(rs.getString("propietario"));
                // Añadir más campos según la estructura de tu tabla
                casas.add(casa);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return casas;
    }
    
    
    // Método para cargar y actualizar listas de dispositivos desde la base de datos
    public List<Dispositivo> obtenerDispositivos() {
        List<Dispositivo> dispositivos = new ArrayList<>();
        Connection conn = null;
        ResultSet rs = null;
        PreparedStatement stmt = null;
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT sensores.sensor_id, sensores.sensorNombre\r\n"
        			+ "FROM sensores\r\n"
        			+ "INNER JOIN areas ON sensores.area_id = areas.area_id\r\n"
        			+ "INNER JOIN casas ON areas.casaAreas_id = casas.casa_id\r\n"
        			+ "WHERE casas.casa_id = ?;\r\n"
        			+ "";
             		
            stmt = conn.prepareStatement(sql);
        	stmt.setInt(1,casaIdActual);
            rs = stmt.executeQuery(); 
            while (rs.next()) {
                Dispositivo dispositivo = new Dispositivo();
                dispositivo.setNombre(rs.getString("sensorNombre"));
                // Añadir más campos según la estructura de tu tabla
                dispositivos.add(dispositivo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return dispositivos;
    }

    // Método para cargar un usuario desde la base de datos
    public Usuario obtenerUsuario(String email) {
        Usuario usuario = null;
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM usuarios WHERE email = ?")) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setEmail(rs.getString("email"));
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setUsuario(rs.getString("username"));
                    usuario.setUsuario_id(rs.getInt("user_id"));
                    // Añadir más campos según la estructura de tu tabla
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }
     
    public static int obtenerCasaIDEmail(String email) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT c.casa_id, c.propietario\r\n"
        			+ "FROM casas c\r\n"
        			+ "JOIN usuarios u ON u.username = c.propietario\r\n"
        			+ "WHERE u.email =?;";
        	stmt = conn.prepareStatement(sql);
        	stmt.setString(1, email);
        	rs = stmt.executeQuery();
        	
        	if(!rs.next()) {
        		 return -1; //si ha ocurrido un fallo
        	}else {
        		 int casaID = rs.getInt("casa_id"); 
        		 return casaID; //Devolvemos el id de la casa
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
        return -1; //-1 si no encuentra el idcasa
        
    }
    
    //Funcion que comprueba que el email del usuario no está previamente asiganado a una casa
    //------------------------------------------------------------------
    public static boolean comprobarUsuarioEmail(String email) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT mc.user_id, mc.casa_id\r\n"
        			+ "FROM miembroscasa mc\r\n"
        			+ "JOIN usuarios u ON mc.user_id = u.user_id\r\n"
        			+ "WHERE u.email = ?;";
        	stmt = conn.prepareStatement(sql);
        	stmt.setString(1, email);
        	rs = stmt.executeQuery();
        	
        	if(!rs.next()) {
        		return true; //devuelve true si el usuario email, no esta asignado a una casa previamente
        	}else {
        		return false; //devuelve false si no se cumple la condicion del usuario email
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
        return false;
    }
    
    //Funcion que crea una nueva casa
    public static void crearCasaNueva(String email, String usuario, String nombreCasa) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "INSERT INTO casas(nombreCasa,propietario) VALUES(?,?)";
        	stmt = conn.prepareStatement(sql);
        	stmt.setString(1, nombreCasa);
        	stmt.setString(2, usuario);
        	rs = stmt.executeQuery();
        	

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
    
    //------------------------------------------------------------------
    //Funcion que asocia inquilino a la casa del usuario que lo ha creado
    public static void asociarUsuarioCasa(int user_id, int casa_id) {
        Connection conn = null;
        Statement stmt = null;
        PreparedStatement stmt2 = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "INSERT INTO miembroscasa(user_id, casa_id) VALUES(" + user_id + ", " + casa_id+ ");";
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
    
    //Funcion que asocia el admin a la nueva casa creada
    
    public static void asociarAdminNuevaCasa(int user_id) {
        Connection conn = null;
        Statement stmt = null;
        PreparedStatement stmt2 = null;
        ResultSet rs = null;
        int casa_id = -1;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT casa_id FROM miembroscasa ORDER BY casa_id DESC LIMIT 1;";
        	stmt = conn.createStatement();
        	rs = stmt.executeQuery(sql);
        	
        	if(rs.next()) {
        		 casa_id = rs.getInt("casa_id");
        	}

        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                asociarUsuarioCasa(user_id, casa_id);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    //Funcion para crear las nuevas areas cuando se crea la casa
    public static void crearAreas(Areas areas,int casa_id) {
        Connection conn = null;
        Statement stmt = null;
        PreparedStatement stmt2 = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "INSERT INTO areas(casaAreas_id, nombreArea) VALUES(" + casa_id + ", '" + areas.getNombre()+ "');";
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
    
    public static int obtenerIDAreas(int casa_id, String nombreArea) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT a.area_id, a.nombreArea, a.casaAreas_id\r\n"
        			+ "FROM areas a\r\n"
        			+ "JOIN casas c ON c.casa_id = a.casaAreas_id\r\n"
        			+ "WHERE c.casa_id = ? AND  a.nombreArea = ?;";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, casa_id);
        	stmt.setString(2, nombreArea);
        	rs = stmt.executeQuery();
        	
        	if(!rs.next()) {
        		 return -1; //si ha ocurrido un fallo
        	}else {
        		 int casaID = rs.getInt("area_id"); 
        		 return casaID; //Devolvemos el id de la casa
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
        return -1; //-1 si no encuentra el idcasa  
    }
    
    //Funcion para crear un nuevo registro para datosareas
    
    public static void crearDatosAreas(int area_id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "INSERT INTO datosareas(areaDatos_id) VALUES(?);";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, area_id);

        	rs = stmt.executeQuery();
        	
        	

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
    
    //Funcion para agregar un nuevo sensor y asociarlo a sensorescategoria 
    public static void crearDispositivo(int area_id,Dispositivo disp ) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ResultSet rs2 = null;
        Statement stmt2 = null;
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "INSERT INTO sensores(area_id,sensorNombre) \r\n"
        			+ "VALUES(?,?);";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, area_id);
        	stmt.setString(2, disp.getNombre());
        	
        	rs = stmt.executeQuery();
        	
        	if(rs.next()) {
        		
        	}
        	

        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                sensorTipo(disp);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    //Funcion que busca el id del sensor para asociarlo a una categoria
    public static void  sensorTipo(Dispositivo disp) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        int sensor_id = -1;
        int opcion = -1;
       
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT * FROM sensores \r\n"
    				+ "ORDER BY sensor_id \r\n"
    				+ "DESC LIMIT 1;";
        	stmt = conn.createStatement();
        	rs = stmt.executeQuery(sql);
        	
        	
        	if(rs.next()) {
        		
        		 sensor_id =  rs.getInt("sensor_id");
        		String tipoSensor = disp.getTipo();
    			opcion = -1;
    			
    			if(tipoSensor.equals("Sensor de Luz")) {
    				opcion = 4; //Luz
    			}else if (tipoSensor.equals("Temperatura y Humedad")) {
    				opcion = 3; //Temp y humedad
    				//asociarUsuarioCasa(opcion, sensor_id);
    			}else if (tipoSensor.equals("Calidad del Aire")){
    				opcion = 1; //Calidad del aire
    				//asociarUsuarioCasa(opcion, sensor_id);
    			}else {
    				opcion = -1;
    			}

        	}

        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                asociarDispCategoria(opcion, sensor_id);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    //Funcion que asocia la categoria segun el sensor_id
    public static void asociarDispCategoria(int tipoSensor, int sensor_id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "INSERT INTO sensorescategoria(sensor_id,categoria_id) \r\n"
        			+ "VALUES(?,?);";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, sensor_id);
        	stmt.setInt(2, tipoSensor);
        	
        	rs = stmt.executeQuery();

        } catch (SQLException se) {
            se.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                asociarAdminNuevaCasa(userIdActual);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
 // Método para asociar dispositivos con áreas desde la base de datos
    public void asociarDispositivosConAreas(List<Areas> areas, List<Dispositivo> dispositivos) {
        // Realiza las operaciones SQL necesarias para asociar dispositivos con áreas
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            for (Areas area : areas) {
                for (Dispositivo dispositivo : dispositivos) {
                    // Realiza las operaciones SQL necesarias para asociar dispositivo con área
                    try (PreparedStatement stmt = conn.prepareStatement("UPDATE sensores SET area_id = ? WHERE sensor_id = ?")) {
                        stmt.setInt(1, area.getId()); // Suponiendo que tienes una columna id en la tabla areas
                        stmt.setInt(2, dispositivo.getId()); // Suponiendo que tienes una columna id en la tabla dispositivos
                        stmt.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
   
    
    // Método para actualizar un usuario en la base de datos
    public void actualizarCasaUsuario(Usuario usuario, Casa nuevaCasa) {
        // Realiza las operaciones SQL necesarias para actualizar la casa del usuario
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement stmt = conn.prepareStatement("UPDATE usuarios SET casa_id = ? WHERE email = ?")) {
            stmt.setInt(1, nuevaCasa.getId()); // Suponiendo que tienes una columna id en la tabla casa y una columna casa_id en la tabla usuarios
            stmt.setString(2, usuario.getEmail());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    //METODOS NUEVOS PARA MEDIAS
    
    public float[] obtenerMediasAreas(Areas area) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        int area_id = area.getId();
        float [] medias = {0,0,0};
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT \r\n"
        			+ "    s.area_id, \r\n"
        			+ "    c.categoriaNombre, \r\n"
        			+ "    AVG(m.valor) AS media_valor\r\n"
        			+ "FROM \r\n"
        			+ "    medida m\r\n"
        			+ "JOIN \r\n"
        			+ "    sensores s ON m.sensor_id = s.sensor_id\r\n"
        			+ "JOIN \r\n"
        			+ "    sensorescategoria sc ON s.sensor_id = sc.sensor_id\r\n"
        			+ "JOIN \r\n"
        			+ "    categorias c ON sc.categoria_id = c.categoria_id\r\n"
        			+ "WHERE \r\n"
        			+ "    s.area_id = ?  \r\n"
        			+ "GROUP BY \r\n"
        			+ "    s.area_id, c.categoriaNombre\r\n"
        			+ "ORDER BY c.categoria_id asc ;\r\n"
        			+ "";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, area_id);
        	
        	
        	rs = stmt.executeQuery();
        	int contador = 0;
        	while(rs.next()) {
        		medias[contador] = rs.getFloat("media_valor"); 
        		contador++;
        	}

        	return medias;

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
        
        return medias;
    }
    
    public float[] obtenerUltimoValorAreas(Areas area) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        int area_id = area.getId();
        float [] ultimos = {0,0,0};
        
        try {
        	conn = DriverManager.getConnection(DB_URL, USER, PASS);
        	String sql = "SELECT \r\n"
        			+ "    s.area_id, \r\n"
        			+ "    c.categoriaNombre, \r\n"
        			+ "    m.valor AS ultimo_valor\r\n"
        			+ "FROM \r\n"
        			+ "    (SELECT \r\n"
        			+ "         m1.sensor_id, \r\n"
        			+ "         m1.valor, \r\n"
        			+ "         m1.horaregistro\r\n"
        			+ "     FROM \r\n"
        			+ "         medida m1\r\n"
        			+ "     JOIN \r\n"
        			+ "         (SELECT \r\n"
        			+ "              sensor_id, \r\n"
        			+ "              MAX(horaregistro) AS ultima_horaregistro\r\n"
        			+ "          FROM \r\n"
        			+ "              medida\r\n"
        			+ "          GROUP BY \r\n"
        			+ "              sensor_id) m2 \r\n"
        			+ "     ON \r\n"
        			+ "         m1.sensor_id = m2.sensor_id \r\n"
        			+ "         AND m1.horaregistro = m2.ultima_horaregistro) m\r\n"
        			+ "JOIN \r\n"
        			+ "    sensores s ON m.sensor_id = s.sensor_id\r\n"
        			+ "JOIN \r\n"
        			+ "    sensorescategoria sc ON s.sensor_id = sc.sensor_id\r\n"
        			+ "JOIN \r\n"
        			+ "    categorias c ON sc.categoria_id = c.categoria_id\r\n"
        			+ "WHERE \r\n"
        			+ "    s.area_id = ?  \r\n"
        			+ "GROUP BY \r\n"
        			+ "    s.area_id, c.categoriaNombre, m.valor\r\n"
        			+ "ORDER BY c.categoria_id asc;"
        			+ "";
        	stmt = conn.prepareStatement(sql);
        	stmt.setInt(1, area_id);
        	
        	
        	rs = stmt.executeQuery();
        	int contador = 0;
        	while(rs.next()) {
        		ultimos[contador] = rs.getFloat("ultimo_valor"); 
        		contador++;
        	}

        	return ultimos;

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
        
        return ultimos;
    }
    
    
    
    
}