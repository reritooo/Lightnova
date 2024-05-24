package pojo;

public class Dispositivo{
	private int id;
	private String nombre;
	private String area;
	private Double consumo;
	private Double temperatura;
	private Double calidadaire;
	private Boolean encendido;
	private String tipo;
	
	/*
	public Dispositivo(String nombre, String area, Double consumo, Double temperatura, Double calidadaire, Boolean encendido) {
	    this.nombre = nombre;
	    this.area = area;
	    this.consumo = consumo;
	    this.temperatura = temperatura;
	    this.calidadaire = calidadaire;
	    this.encendido = encendido;
	}
	*/
	
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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