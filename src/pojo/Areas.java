package pojo;

<<<<<<< Updated upstream
import java.util.List;

public class Areas{
	private String nombre;
	private String propietario;
	private Double consumoMedio;
	private Double calidadAire;
	private Double temperatura;
	private List<Dispositivo> Dispositivo;
	
	
	public Double getTemperatura() {
		return temperatura;
	}
	public void setTemperatura(Double temperatura) {
		this.temperatura = temperatura;
	}
	public Double getCalidadAire() {
		return calidadAire;
	}
	public void setCalidadAire(Double calidadAire) {
		this.calidadAire = calidadAire;
	}
	
=======
public class Areas{
	private String nombre;
	private String propietario;
	private int numeroElementos;
	private Double consumoMedio;

>>>>>>> Stashed changes
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
<<<<<<< Updated upstream
	
=======
	public int getNumeroElementos() {
		return numeroElementos;
	}
	public void setNumeroElementos(int numeroElementos) {
		this.numeroElementos = numeroElementos;
	}
>>>>>>> Stashed changes
	public Double getConsumoMedio() {
		return consumoMedio;
	}
	public void setConsumoMedio(Double consumoMedio) {
		this.consumoMedio = consumoMedio;
	}
<<<<<<< Updated upstream
	public List<Dispositivo> getDispositivo() {
		return Dispositivo;
	}
	public void setDispositivo(List<Dispositivo> dispositivo) {
		Dispositivo = dispositivo;
	}
=======
	
	
>>>>>>> Stashed changes
}