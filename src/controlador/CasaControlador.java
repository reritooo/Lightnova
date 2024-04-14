package controlador;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXTextField;

import bbdd.MariaDB;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pojo.Areas;
import pojo.Casa;
import pojo.Dispositivo;
import pojo.Usuario;

public class CasaControlador implements Initializable{
	
	private Stage stage;
    

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }
    
    @FXML
    private JFXListView<String> ListaAreas;

    @FXML
    private JFXListView<String> ListaDispositivos;
    
    @FXML
    private JFXTextField EditTextEmailCasa;
    
    @FXML
    private JFXTextField EditTextNombreCasa;
    
    
    @Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
    	setListas();
	}
    
    ObservableList<String> ListaAreas2;
    ObservableList<String> ListaDisp2;
    
    //Funcion Para cerrarSesion

    @FXML
    void cerrarSesion(ActionEvent event) {
        try {
            // Obtén el MenuItem que desencadenó el evento
            MenuItem menuItem = (MenuItem) event.getSource();

            // Obtén el Node que contiene el MenuItem
            Node node = menuItem.getParentPopup().getOwnerNode();

            // Obtén la escena desde el Node
            Scene scene = node.getScene();

            // Obtén el Stage desde la Scene
            Stage primaryStage = (Stage) scene.getWindow();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/LoginGUI.fxml"));

            LoginControlador control = new LoginControlador();
            
            control.setStage(primaryStage);
            loader.setController(control);

            Parent root = loader.load();
            
            Stage nuevaStage = new Stage();
            
            primaryStage.close();
            nuevaStage.setScene(new Scene(root));
            nuevaStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    @FXML
    //Abre la ventana para añadir Area
    void addAreas(ActionEvent event) {
    	try {
    		FXMLLoader loaderAddDisp = new FXMLLoader(getClass().getResource("/Vistas/PantallaAddArea.fxml"));
    		
    		controladorVistaAddArea controladorAddArea = new controladorVistaAddArea();
    		loaderAddDisp.setController(controladorAddArea);
    		
    		Parent vistaAddDisp = loaderAddDisp.load();
    		
    		ListaAreas2 = controladorAddArea.updateList();
    		updateListasAreas(ListaAreas2);
    		
    		Stage stageAddDisp = new Stage();
    		
    		
    		stageAddDisp.initModality(Modality.WINDOW_MODAL);
    		stageAddDisp.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageAddDisp.setScene(new Scene(vistaAddDisp));
    		stageAddDisp.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    }
    	
    	
}
    
    @FXML
    //Abre la ventana para añadir Dispositivos
    void addDispositivos(ActionEvent event) {
    	try {
    		FXMLLoader loaderAddDisp = new FXMLLoader(getClass().getResource("/Vistas/PantallaAddDisp.fxml"));
    		
    		controladorVistaAddDisp controladorAddDisp = new controladorVistaAddDisp();
    		loaderAddDisp.setController(controladorAddDisp);
    		
    		Parent vistaAddDisp = loaderAddDisp.load();

    		
    		
    		Stage stageAddDisp = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageAddDisp.initModality(Modality.WINDOW_MODAL);
    		stageAddDisp.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageAddDisp.setScene(new Scene(vistaAddDisp));
    		
    		
    		stageAddDisp.show();
    		
    		ListaDisp2 = controladorAddDisp.updateList();
    		updateListasDisp(ListaDisp2);
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    	
    }
    
    
    public void updateListasAreas(ObservableList<String> items) {  	
    	ListaAreas.setItems(items);
    	ListaAreas.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    
    }
    
    public void updateListasDisp(ObservableList<String> items) {  	
    	ListaDispositivos.setItems(items);
    	ListaDispositivos.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    
    }
    
    //Funcion que settea las listas en la ventana de CrearcasaGUI
    public void setListas() {
        try {
            cargarYActualizarListasAreas();
            cargarYActualizarListasDispositivos();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void cargarYActualizarListasAreas() throws IOException {
        ObservableList<String> nombresAreas = FXCollections.observableArrayList();
        try (Reader reader = new FileReader("Areas.json")) {
            Gson gson = new Gson();
            Type tipoListaAreas = new TypeToken<Vector<Areas>>() {}.getType();
            Vector<Areas> areas = gson.fromJson(reader, tipoListaAreas);
            if (areas != null) {
                for (Areas area : areas) {
                    nombresAreas.add(area.getNombre());
                }
            }
        }
        ListaAreas.setItems(nombresAreas);
    }

    private void cargarYActualizarListasDispositivos() throws IOException {
        ObservableList<String> nombresDisp = FXCollections.observableArrayList();
        try (Reader reader = new FileReader("Dispositivos.json")) {
            Gson gson = new Gson();
            Type tipoListaDispositivos = new TypeToken<Vector<Dispositivo>>() {}.getType();
            Vector<Dispositivo> dispositivos = gson.fromJson(reader, tipoListaDispositivos);
            if (dispositivos != null) {
                for (Dispositivo dispositivo : dispositivos) {
                    nombresDisp.add(dispositivo.getNombre());
                }
            }
        }
        ListaDispositivos.setItems(nombresDisp);
    }

    
    public void updateListas(ObservableList<String> items1, ObservableList<String> items2) {
    	updateListasAreas(items1);
    	updateListasDisp(items2);
    }
    
    @FXML
    void addCasa(ActionEvent event) {
        String email = EditTextEmailCasa.getText();
        String nombreCasa = EditTextNombreCasa.getText();

        // Cargar áreas y dispositivos
        List<Areas> areas = cargarAreas();
        List<Dispositivo> dispositivos = cargarDispositivos();
        asociarDispositivosConAreas(areas, dispositivos);

        // Crear la casa y asociar las áreas
        Casa casa = new Casa();
        casa.setNombre(nombreCasa);
        casa.setAreas(areas);

        // Cargar el usuario y actualizar su información
        Usuario usuario = cargarUsuario(email);
        if (usuario != null) {
            actualizarCasaUsuario(usuario, casa);
            guardarUsuario(usuario);
            
            
        } else {
            // Manejo de error si el usuario no se encuentra
        }
    }
    
    /*
    private List<Areas> cargarAreas() {
        try (Reader reader = new FileReader("Areas.json")) {
            Gson gson = new Gson();
            Type tipoListaAreas = new TypeToken<List<Areas>>(){}.getType();
            return gson.fromJson(reader, tipoListaAreas);
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    } */
    
    private List<Areas> cargarAreas(){
    	MariaDB mariadb = new MariaDB();
    	return mariadb.obtenerAreas();
    }
    /*
    private List<Dispositivo> cargarDispositivos() {
        try (Reader reader = new FileReader("Dispositivos.json")) {
            Gson gson = new Gson();
            Type tipoListaDispositivos = new TypeToken<List<Dispositivo>>(){}.getType();
            return gson.fromJson(reader, tipoListaDispositivos);
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
	*/
    private List<Dispositivo> cargarDispositivos() {
        MariaDB mariaDB = new MariaDB(); // Crear una instancia de MariaDB
        return mariaDB.obtenerDispositivos(); // Llamar al método desde la instancia
    }
    /*
    private void asociarDispositivosConAreas(List<Areas> areas, List<Dispositivo> dispositivos) {
        if (areas == null || dispositivos == null) return;

        for (Areas area : areas) {
            if (area.getDispositivo() == null) {
                area.setDispositivo(new ArrayList<>());
            }
        }

        for (Dispositivo dispositivo : dispositivos) {
            if (dispositivo.getArea() == null) continue;

            for (Areas area : areas) {
                if (dispositivo.getArea().equals(area.getNombre())) {
                    area.getDispositivo().add(dispositivo);
                }
            }
        }
    }*/
    private void asociarDispositivosConAreas(List<Areas> areas, List<Dispositivo> dispositivos) {
        MariaDB mariaDB = new MariaDB(); // Crear una instancia de MariaDB
        mariaDB.asociarDispositivosConAreas(areas, dispositivos); // Llamar al método desde la instancia
    }
    /*
    private Usuario cargarUsuario(String email) {
        try (Reader reader = new FileReader("Usuario.json")) {
            Gson gson = new Gson();
            Type tipoListaUsuarios = new TypeToken<List<Usuario>>(){}.getType();
            List<Usuario> usuarios = gson.fromJson(reader, tipoListaUsuarios);
            for (Usuario usuario : usuarios) {
                if (usuario.getEmail().equals(email)) {
                    return usuario;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null; // Considera devolver un nuevo usuario si no existe
    }
    */
    private Usuario cargarUsuario(String email) {
        MariaDB mariaDB = new MariaDB(); // Crear una instancia de MariaDB
        return mariaDB.obtenerUsuario(email); // Llamar al método desde la instancia
    }
    private void guardarUsuario(Usuario usuarioActualizado) {
        try (Reader reader = new FileReader("Usuario.json")) {
            Gson gson = new Gson();
            Type tipoListaUsuarios = new TypeToken<List<Usuario>>(){}.getType();
            List<Usuario> usuarios = gson.fromJson(reader, tipoListaUsuarios);

            if (usuarios == null) usuarios = new ArrayList<>();

            boolean usuarioEncontrado = false;
            for (int i = 0; i < usuarios.size(); i++) {
                if (usuarios.get(i).getEmail().equals(usuarioActualizado.getEmail())) {
                    usuarios.set(i, usuarioActualizado);
                    usuarioEncontrado = true;
                    break;
                }
            }

            if (!usuarioEncontrado) usuarios.add(usuarioActualizado);

            try (Writer writer = new FileWriter("Usuario.json")) {
                gson = new GsonBuilder().setPrettyPrinting().create();
                gson.toJson(usuarios, writer);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /*
    private void actualizarCasaUsuario(Usuario usuario, Casa nuevaCasa) {
        List<Casa> casas = usuario.getCasa();
        if (casas == null) {
            casas = new ArrayList<>();
        }

        boolean casaExistenteActualizada = false;
        for (Casa casa : casas) {
            if (casa.getNombre().equals(nuevaCasa.getNombre())) {
                casa.setAreas(nuevaCasa.getAreas());
                casaExistenteActualizada = true;
                break;
            }
        }

        if (!casaExistenteActualizada) {
            casas.add(nuevaCasa);
        }

        usuario.setCasa(casas);
    }*/
    private void actualizarCasaUsuario(Usuario usuario, Casa nuevaCasa) {
        MariaDB mariaDB = new MariaDB(); // Crear una instancia de MariaDB
        mariaDB.actualizarCasaUsuario(usuario, nuevaCasa); // Llamar al método desde la instancia
    }
    
    private void actualizarListViewsDespuesDeLimpiar() {
        // Crear listas vacías
        ObservableList<String> listaVaciaAreas = FXCollections.observableArrayList();
        ObservableList<String> listaVaciaDispositivos = FXCollections.observableArrayList();

        // Actualizar los ListView
        ListaAreas.setItems(listaVaciaAreas);
        ListaDispositivos.setItems(listaVaciaDispositivos);
    }
    
    @FXML
    void VolverPantallaAdmin(ActionEvent event) throws IOException {
    	 FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/AdminGUI.fxml"));
         AdminControlador controlAdmin = new AdminControlador();
         loader.setController(controlAdmin);
         Parent root = loader.load();

         Node source = (Node) event.getSource();
         stage = (Stage) source.getScene().getWindow();
         stage.close();

         Stage nuevaStage = new Stage();
         nuevaStage.setScene(new Scene(root));
         nuevaStage.show();
         controlAdmin.setStage(nuevaStage);
    }


}