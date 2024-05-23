package pojo;

import java.util.List;

public class Casa {
	
	private int id;
	private String nombre;
	private String propietario;
	private List<Areas> Areas;

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public List<Areas> getAreas() {
		return Areas;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public void setAreas(List<Areas> areas) {
		Areas = areas;
	}
}
