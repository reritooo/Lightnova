package pojo;

import java.util.List;

public class Casa {
	
	private String nombre;
	private List<Areas> Areas;
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public List<Areas> getAreas() {
		return Areas;
	}
	public void setAreas(List<Areas> areas) {
		Areas = areas;
	}
}
