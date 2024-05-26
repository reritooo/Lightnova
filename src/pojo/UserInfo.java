package pojo;

public class UserInfo {
    private int rol;
    private int userId;

    public UserInfo(int rol, int userId) {
        this.rol = rol;
        this.userId = userId;
    }

    public int getRol() {
        return rol;
    }

    public int getUserId() {
        return userId;
    }

	public void setRol(int rol) {
		this.rol = rol;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}
}
