package controlador;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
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
import bbdd.MariaDB;

public class controladorVistaPrincipal implements Initializable {

//Elementos FXML
//--------------------------------------------------------------------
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
    
    @FXML
    private JFXButton turnOnButton;

    @FXML
    private JFXButton highModeButton;
    
	@FXML
    private Menu menuBar;
	
    private Usuario usuario;
    
    @FXML
   // private BarChart<?, ?> graficoAreas;
    
    private Stage stage;
    
//Variable Globales
  //--------------------------------------------------------------------
    String nombreInquilino;
    
	controladorAddInq controladorInquilino = new controladorAddInq();
    
    public String getNombreInquilino() {
		return nombreInquilino;
	}

	public void setNombreInquilino(String nombreInquilino) {
		this.nombreInquilino = nombreInquilino;
	}
  
	public List<Casa> casasList = new ArrayList<>() ;

	public List<Areas> areasList = new ArrayList<>();
    
    public List<Dispositivo> dispositivosList = new ArrayList<>();
    
    private List<MenuItem> inquilinosMenu = new ArrayList<>();
    
    //Creamos el objeto MariaDB para llamar a las funciones
    static MariaDB mariadb = new MariaDB();    
    //Variable que nos dice si esta en bajo consumo ya o no.
    static boolean bajoConsumo = mariadb.bajoConsumoActivado; //true si esta activado el bajo consumo
    //Variable que nos dice si el sistema esta apagado o no.
    static boolean sistemaApagado = mariadb.sistemaApagado; //true si esta apagado el sistema

	private JsonObject datosUsuario;
	
	
//Getters y Setters
 //--------------------------------------------------------------------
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

	public void setDispositivosList(List<Dispositivo> dispositivosList) {
		this.dispositivosList = dispositivosList;
	}

	public List<Dispositivo> getDispositivosList() {
		return dispositivosList;
	}

	public void setAreasList(List<Areas> areasList) {
		this.areasList = areasList;
	}
	
	public List<Areas> getAreasList() {
		return areasList;
	}

	public void setCasasList(List<Casa> casasList) {
		this.casasList = casasList;
	}
	
	public List<Casa> getCasasList() {
		return casasList;
	}

//Botones
	 //--------------------------------------------------------------------
    //IMPORTANTE FUNCION PARA LEER EL EMAILs
    public void setDatosUsuario(JsonObject datosUsuario) {
        this.datosUsuario = datosUsuario;
        // Suponiendo que el nombre del usuario se guarda en la clave "nombre" en el JSON
        String nombreUsuario = datosUsuario.get("usuario").getAsString();
        lblUsuario.setText("¡Bienvenido Propietario: " + nombreUsuario + "!");
        
        String emailUser = datosUsuario.get("email").getAsString();
       
        
        String jsonString = datosUsuario.toString();
        Gson gson = new Gson();
     
        usuario = gson.fromJson(jsonString, Usuario.class);  
        
        List<Casa> casasList1 = usuario.getCasa();
        
        List<Areas> areasList1 = null;
        List<Dispositivo> dispositivosList1 = null;
		for (Casa casa : casasList1) {
            areasList1 = casa.getAreas();
            // Iterar sobre las áreas y obtener los dispositivos
            for (Areas areas : areasList1) {
                 dispositivosList1 = areas.getDispositivo();
                // Aquí puedes hacer lo que necesites con la lista de dispositivos
                for (Dispositivo dispositivo : dispositivosList1) {
                    
                }                
            }           
        }
        
        this.areasList = areasList1;
        this.casasList = casasList1;
        this.dispositivosList = dispositivosList1;
        
        setListaAreas();
    }
    
    //Funcion q van a realizar los nuevos Itemhandler
    EventHandler<ActionEvent> menuItemHandler = new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent event) {
            // Acción a realizar cuando se pulsa cualquier MenuItem
            System.out.println("¡Se hizo clic en un MenuItem!");
        }
    };
  //-------------------------------------------------
    public void setInquilino() {
		 MenuItem nuevoItem = new MenuItem(getNombreInquilino());
    	
    	nuevoItem.setId("inquilino" + inquilinosMenu.size() );
    	
    	nuevoItem.setOnAction(menuItemHandler);
    	
    	inquilinosMenu.add(nuevoItem);
    	menuBar.getItems().add(nuevoItem);
    }
    
  //-------------------------------------------------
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
    	
    	//setInquilino();
    	
    }
  //-------------------------------------------------
    //Funcion MenuBar
    @FXML
    void addInquilino(ActionEvent event) {
    	
    }
   
  //-------------------------------------------------
    @FXML
    void apagarSistema(ActionEvent event) {
    	try {
    		if(!sistemaApagado) {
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
    			
    			
    		}

		} catch(Exception e) {
			e.printStackTrace();
		}finally {
			sistemaApagado = true;
		}
    }
	
  //-------------------------------------------------
    @FXML
    void activarBajoConsumo(ActionEvent event) {
    	try {
    		
    		if(bajoConsumo ==false) {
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
    		
			
			
    		}
    			
    		
		} catch(Exception e) {
			e.printStackTrace();
		}finally {
			bajoConsumo = true;
		}
    }
    
  //-------------------------------------------------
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
    
  //-------------------------------------------------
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
    
  //-------------------------------------------------
    //Prueba para actualizar la vista principal pulsando el boton de actualizar
    void updateView(ActionEvent event) {
    	setListaAreas();
    	//setListaDisp();	
    	//datosGrafico();
    }
    
  //-------------------------------------------------
    //Metodo para agregar elementos a la ListView de Areas
    public void setListaAreas() {
    	areasList = mariadb.obtenerAreas();
    	dispositivosList = mariadb.obtenerDispositivos();

    	//Creamos una lista apartir de la lista de Dispositivos
    	ObservableList<String> nombresAreas= FXCollections.observableArrayList();
    	for (Areas area: areasList) {
    		nombresAreas.add(area.getNombre());
    	}
    	//Actualizamos el ListView
    	updateListaAreas(nombresAreas);
    }
    
    //Metodo para obtener los dispositivos de toda la casa
    public void setListaDisp() {
    	dispositivosList = mariadb.obtenerDispositivos();
    	
    }
  
    //-------------------------------------------------
    public void updateListaAreas(ObservableList<String> items) {
    	areasLista.setItems(items);
    	areasLista.getStylesheets().addAll(getClass().getResource("/vistas/vistasListas.css").toExternalForm());
    }
    
    //-------------------------------------------------
	//Funcion que abre la ventana con los datos de cada dispositivo seleccionado en el ListviewArea
	public void openArea(String selectedItem) {
		try {

	        // Verifica que el valor no sea nulo antess de intentar abrir la ventana
	        if (selectedItem != null && !selectedItem.isEmpty()) {
	            FXMLLoader loaderActualizarApp = new FXMLLoader(
	                    getClass().getResource("/Vistas/PantallaDatosAreaList.fxml"));

	            controladorDatosAreaList controlador = new controladorDatosAreaList();
	            loaderActualizarApp.setController(controlador);

	            Parent vistaActualizarApp = loaderActualizarApp.load();

	            Stage stageActualizarApp = new Stage();

	            // Iniciamos la modalidad para evitar sobrecarga de pantallas
	            stageActualizarApp.initModality(Modality.WINDOW_MODAL);

	            // Obtén el Stage a través del nodo principal de la escena
	            Stage primaryStage = (Stage) areasLista.getScene().getWindow();
	            stageActualizarApp.initOwner(primaryStage);

	            stageActualizarApp.setScene(new Scene(vistaActualizarApp));
	            
	            float[] medias = {0,0,0};
	            float[] ultimos = {0,0,0};
	            
	    		for(Areas area: areasList) {
	    			if(area.getNombre().equals(selectedItem)) {
	    				medias = mariadb.obtenerMediasAreas(area);
	    				ultimos = mariadb.obtenerUltimoValorAreas(area);
	    			}
	    			
	    		}
	    		
	    		controlador.buscarArea(selectedItem,areasList, dispositivosList,medias,ultimos);
	            stageActualizarApp.show();
	            
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	//-------------------------------------------------
	//Funcion MenuList-Boton Cerrar Sesion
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
    	
    //--------------------------------------------------
    //Funcion del boton Mas Opciones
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
			
			
			control.pasarDatosUsuarioAreas(dispositivosList, areasList);
			Stage nuevaStage = new Stage();
			
			
			
			
			nuevaStage.setScene(new Scene(root));
			nuevaStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
     	
    }
    
    //-------------------------------------------------
    //Funcion para encender el sistema
    @FXML
    void EncenderSistema(ActionEvent event) {
    	try {
    		
    		if(sistemaApagado) {
        		Node source = (Node) event.getSource();
        		
        		Stage primaryStage = (Stage) source.getScene().getWindow();
        		
    			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaEncenderSistema.fxml"));
    			
    			controladorEncenderSistema control = new controladorEncenderSistema();
    			
    			control.setStage(primaryStage);
    			loader.setController(control);

    			Parent root = loader.load();
    			
    			
    			control.pasarDatos(dispositivosList);
    			Stage nuevaStage = new Stage();
    			
    			nuevaStage.setScene(new Scene(root));
    			nuevaStage.show();
    			
    		}

		} catch(Exception e) {
			e.printStackTrace();
		}finally {
			sistemaApagado = false;
		}
    }
    //-------------------------------------------------
    //Funcion Para activar el consumo Normal
    @FXML
    void activarAltoConsumo(ActionEvent event) {
    	try {
    		if(bajoConsumo == true) {
    		Node source = (Node) event.getSource();
    		
    		Stage primaryStage = (Stage) source.getScene().getWindow();
    		
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vistas/PantallaHighMode.fxml"));
			
			controladorHighMode control = new controladorHighMode();
			
			control.setStage(primaryStage);
			loader.setController(control);

			Parent root = loader.load();
			
			
			//control.pasarDatosUsuarioAreas(casasList, areasList);
			Stage nuevaStage = new Stage();
			
			nuevaStage.setScene(new Scene(root));
			nuevaStage.show();
			
			
    		}
		} catch(Exception e) {
			e.printStackTrace();
		}finally {
			bajoConsumo = false;
		}
		
    }
    
    //Inicializador que inicia las listView
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		//Generamos las vistas de la listas con el inicializador
		//setListaDisp();
		
		
		setListaAreas();
		setListaDisp();
		areasLista.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
		    if (newValue != null) {
		        // Abre la nueva ventana cuando se selecciona un elemento
		        openArea(newValue);
		        // No limpiar la selección del ListView aqui
		    }
		});

	}
}
