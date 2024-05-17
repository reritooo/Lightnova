package pojo;

import java.util.List;

public class Areas{
	private int id;
	private String nombre;
	private String propietario;
	private Double consumoMedio;
	private Double calidadAire;
	private Double temperatura;
	private Float humedad;
	private List<Dispositivo> Dispositivo;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Double getTemperatura() {
		return temperatura;
	}
	public void setTemperatura(float f) {
		this.temperatura = (double) f;
	}
	public Double getCalidadAire() {
		return calidadAire;
	}
	public void setCalidadAire(float f) {
		this.calidadAire = (double) f;
	}
	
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
	
	public Double getConsumoMedio() {
		return consumoMedio;
	}
	public void setConsumoMedio(float f) {
		this.consumoMedio = (double) f;
	}
	public List<Dispositivo> getDispositivo() {
		return Dispositivo;
	}
	public void setDispositivo(List<Dispositivo> dispositivo) {
		Dispositivo = dispositivo;
	}
	public Float getHumedad() {
		return humedad;
	}
	public void setHumedad(Float humedad) {
		this.humedad = humedad;
	}
}