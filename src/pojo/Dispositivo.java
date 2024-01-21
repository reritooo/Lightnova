package pojo;

public class Dispositivo{
	private String nombre;
	private String area;
	private Double consumo;
	private Double temperatura;
	private Double calidadaire;
	private Boolean encendido;
	
	

	public Dispositivo(String nombre, String seleccionArea, Double consumo, Double temperatura, Double calidad, boolean b) {
		// TODO Auto-generated constructor stub
	}
	public Double getTemperatura() {
		return temperatura;
	}
	public void setTemperatura(Double temperatura) {
		this.temperatura = temperatura;
	}
	public Double getCalidadaire() {
		return calidadaire;
	}
	public void setCalidadaire(Double calidadaire) {
		this.calidadaire = calidadaire;
	}
	public Boolean getEncendido() {
		return encendido;
	}
	public void setEncendido(Boolean encendido) {
		this.encendido = encendido;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public Double getConsumo() {
		return consumo;
	}
	public void setConsumo(Double consumo) {
		this.consumo = consumo;
	}

	
	
}