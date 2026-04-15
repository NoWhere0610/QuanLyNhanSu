package pro230.Model;

public class User {

    private int userId;
    private int nvId;
    private String username;
    private String password;
    private String viTri;

    public User() {
    }

    public User(int userId, int nvId, String username, String password, String viTri) {
        this.userId = userId;
        this.nvId = nvId;
        this.username = username;
        this.password = password;
        this.viTri = viTri;
    }


    public User(int nvId, String username, String password, String viTri) {
        this.nvId = nvId;
        this.username = username;
        this.password = password;
        this.viTri = viTri;
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getViTri() {
        return viTri;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }

    public int getNvId() {
        return nvId;
    }

    public void setNvId(int nvId) {
        this.nvId = nvId;
    }

}
