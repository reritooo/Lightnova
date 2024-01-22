package controlador;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.jfoenix.controls.JFXButton;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pojo.Areas;
import pojo.Casa;
import pojo.Dispositivo;
import pojo.Usuario;

public class controladorVistaPrincipal implements Initializable {

    @FXML 
    public ListView<String> dispositivosLista;


    @FXML
    private JFXButton masOpcionesButton;

    @FXML
    private JFXButton updateButton;

    @FXML
    public ListView<String> areasLista;

    @FXML
    private MenuItem cerrarSesionButton;
    
    @FXML
    private Label lblUsuario;
    
    @FXML
    private JFXButton agregarInq;
    
    String nombreInquilino;
    
    public String getNombreInquilino() {
		return nombreInquilino;
	}

	public void setNombreInquilino(String nombreInquilino) {
		this.nombreInquilino = nombreInquilino;
	}

	@FXML
    private Menu menuBar;
    
    private List<MenuItem> inquilinosMenu = new ArrayList<>();
 
    
    private Usuario usuario;
    
    public List<Casa> casas = new ArrayList<>() ;

	public List<Casa> getCasas() {
		return casas;
	}

	public void setCasas(List<Casa> casas) {
		this.casas = casas;
	}

	public List<Areas> getAreas() {
		return areas;
	}

	public void setAreas(List<Areas> areas) {
		this.areas = areas;
	}

	public List<Dispositivo> getDispositivos() {
		return dispositivos;
	}

	public void setDispositivos(List<Dispositivo> dispositivos) {
		this.dispositivos = dispositivos;
	}

	controladorAddInq controladorInquilino = new controladorAddInq();

	public List<Areas> areas = new ArrayList<>();
    
    public List<Dispositivo> dispositivos = new ArrayList<>();
    
    //Funcion q van a realizar los nuevos Itemhandler
    EventHandler<ActionEvent> menuItemHandler = new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent event) {
            // Acción a realizar cuando se pulsa cualquier MenuItem
            System.out.println("¡Se hizo clic en un MenuItem!");
        }
    };
    
    public void setInquilino() {
		 MenuItem nuevoItem = new MenuItem(getNombreInquilino());
    	
    	nuevoItem.setId("inquilino" + inquilinosMenu.size() );
    	
    	nuevoItem.setOnAction(menuItemHandler);
    	
    	inquilinosMenu.add(nuevoItem);
    	menuBar.getItems().add(nuevoItem);
    }
    
    
    //Funcion boton para MenuBar
    @FXML
    void agregarInquilino(ActionEvent event) {

    	try {
    		Node source = (Node) event.getSource();
    		
    		Stage primaryStage = (Stage) source.getScene().getWindow();
    		
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaFormularioInq.fxml"));
			
			controladorAddInq control = new controladorAddInq();
			
			control.setStage(primaryStage);
			loader.setController(control);

			Parent root = loader.load();
			Stage nuevaStage = new Stage();
			
			nuevaStage.setScene(new Scene(root));
			nuevaStage.show();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
    	
    	setInquilino();

    	

    	
    	/*
    	MenuItem nuevoItem = new MenuItem("Prueba");
    	//agregarInq.setOnAction((EventHandler<ActionEvent>) event); 
    	
    	nuevoItem.setId("inquilino" + inquilinosMenu.size() );
    	
    	nuevoItem.setOnAction(menuItemHandler);
    	
    	inquilinosMenu.add(nuevoItem);
    	menuBar.getItems().add(nuevoItem);
    	*/
    }
    
    

    
    //Funcion MenuBar
    @FXML
    void addInquilino(ActionEvent event) {
    	
    }
    
    
    
    @FXML
   // private BarChart<?, ?> graficoAreas;
    
    private Stage stage;
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public Stage getStage() {
        return stage;
    }
    
    //Setter y Getter de Usuario
    public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}



	private JsonObject datosUsuario;
    
    
    //IMPORTANTE FUNCION PARA LEER EL EMAILs
    public void setDatosUsuario(JsonObject datosUsuario) {
        this.datosUsuario = datosUsuario;
        // Suponiendo que el nombre del usuario se guarda en la clave "nombre" en el JSON
        String nombreUsuario = datosUsuario.get("usuario").getAsString();
        lblUsuario.setText("¡Bienvenido Propietario: " + nombreUsuario + "!");
        
        String jsonString = datosUsuario.toString();
        Gson gson = new Gson();
        
        
        usuario = gson.fromJson(jsonString, Usuario.class);  
        
        casas = usuario.getCasa();        

        // Recorrer la lista de Casas
        for (Casa casa : casas) {
            // Obtener la lista de Areas de cada Casa
            List<Areas> areas = casa.getAreas();
            
            // Agregar las Areas a la lista general de Areas
            areas.addAll(areas);

            // Recorrer la lista de Areas
            for (Areas area : areas) {
                // Obtener la lista de Disp de cada Area
                List<Dispositivo> disp = area.getDispositivo();

                // Agregar los Disp a la lista general de Disp
                dispositivos.addAll(disp);
            }
        }
        
    }
    
    @FXML
    void apagarSistema(ActionEvent event) {
    	try {
    		Node source = (Node) event.getSource();
    		
    		Stage primaryStage = (Stage) source.getScene().getWindow();
    		
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaApagarSistema.fxml"));
			
			controladorApagarSistema control = new controladorApagarSistema();
			
			control.setStage(primaryStage);
			loader.setController(control);

			Parent root = loader.load();
			Stage nuevaStage = new Stage();
			
			nuevaStage.setScene(new Scene(root));
			nuevaStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
    }
	

    @FXML
    void activarBajoConsumo(ActionEvent event) {
    	try {
    		Node source = (Node) event.getSource();
    		
    		Stage primaryStage = (Stage) source.getScene().getWindow();
    		
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaLowMode.fxml"));
			
			controladorLowMode control = new controladorLowMode();
			
			control.setStage(primaryStage);
			loader.setController(control);

			Parent root = loader.load();
			Stage nuevaStage = new Stage();
			
			nuevaStage.setScene(new Scene(root));
			nuevaStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
    }

    
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		//Generamos las vistas de la listas con el inicializador
		//setListaDisp();
		
		setListaAreas();
		areasLista.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
		    if (newValue != null) {
		        // Abre la nueva ventana cuando se selecciona un elemento
		        openArea(newValue);
		        // No limpiar la selección del ListView aqui
		    }
		});

	}
	
		

	
    @FXML
    void addArea(ActionEvent event) {
    	try {
    		FXMLLoader loaderAddArea = new FXMLLoader(getClass().getResource("/Vistas/PantallaAddArea.fxml"));
    		
    		controladorVistaAddArea controladorAddArea = new controladorVistaAddArea();
    		loaderAddArea.setController(controladorAddArea);
    		
    		Parent vistaAddArea = loaderAddArea.load();
    		
    		
    		Stage stageAddArea = new Stage();
    		
    		//Iniciamos la modalidad para evitar sobrecarga de pantallas
    		
    		stageAddArea.initModality(Modality.WINDOW_MODAL);
    		stageAddArea.initOwner(((Node)(event.getSource())).getScene().getWindow());
    		
    		stageAddArea.setScene(new Scene(vistaAddArea));
    		stageAddArea.show();
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    

    //Al pulsar el boton Añadir Dispositivo, nos despliega una nueva pantalla, con varios TextField
    @FXML
    void addDisp(ActionEvent event) {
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
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    
    //Prueba para actualizar la vista principal pulsando el boton de actualizar
    void updateView(ActionEvent event) {
    	setListaAreas();
    	//setListaDisp();	
    	//datosGrafico();
    }
    
    
    //Metodo para agregar elementos a la ListView de Areas
    public void setListaAreas() {
    	Vector<Areas> areas = new Vector<Areas>();
    	
    	try(Reader reader = new FileReader("Areas.json")){
    		Gson gson = new Gson();
    		Type tipoListaAreas = new TypeToken<Vector<Areas>>(){}.getType();
    		areas = gson.fromJson(reader, tipoListaAreas);
    	}catch (IOException e) {
    		e.printStackTrace();
    	}
    	
    	if (areas == null) {
            areas = new Vector<Areas>(); // Inicializa 'areas' como una lista vacía si es null
        }
    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresAreas= FXCollections.observableArrayList();
    	for (Areas area: areas) {
    		nombresAreas.add(area.getNombre());
    	}
    	//Actualizamos el ListView
    	updateListaAreas(nombresAreas);
    }
    
    public void updateListaAreas(ObservableList<String> items) {
    	areasLista.setItems(items);
    	areasLista.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    }
    
	//Funcion que abre la ventana con los datos de cada dispositivo seleccionado en el ListviewArea
	private void openArea(String selectedItem) {
		try {

	        // Verifica que el valor no sea nulo antes de intentar abrir la ventana
	        if (selectedItem != null && !selectedItem.isEmpty()) {
	            FXMLLoader loaderActualizarApp = new FXMLLoader(
	                    getClass().getResource("/Vistas/PantallaDatosArea.fxml"));

	            controladorDatosArea controladorActualizarApp = new controladorDatosArea();
	            loaderActualizarApp.setController(controladorActualizarApp);

	            Parent vistaActualizarApp = loaderActualizarApp.load();

	            Stage stageActualizarApp = new Stage();

	            // Iniciamos la modalidad para evitar sobrecarga de pantallas
	            stageActualizarApp.initModality(Modality.WINDOW_MODAL);

	            // Obtén el Stage a través del nodo principal de la escena
	            Stage primaryStage = (Stage) dispositivosLista.getScene().getWindow();
	            stageActualizarApp.initOwner(primaryStage);

	            stageActualizarApp.setScene(new Scene(vistaActualizarApp));
	            stageActualizarApp.show();
	            controladorActualizarApp.buscarArea(selectedItem);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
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
    void masOpciones(ActionEvent event) {
    	try {
    		Node source = (Node) event.getSource();
    		
    		Stage primaryStage = (Stage) source.getScene().getWindow();
    		
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaMasOpciones.fxml"));
			
			controladorMasOpciones control = new controladorMasOpciones();
			
			control.setStage(primaryStage);
			loader.setController(control);

			Parent root = loader.load();
			Stage nuevaStage = new Stage();
			
			nuevaStage.setScene(new Scene(root));
			nuevaStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
    }
}
