package pro230.Service;

import java.util.ArrayList;
import java.util.List;
import pro230.Model.User;
import java.sql.ResultSet;
import pro230.CRUD.CRUD_14411;

public class LoginService {

    private final List<User> usList;
    private String Username;
    private String ViTri;
    private int nvID;

    public LoginService() {
        usList = new ArrayList<>();
    }

    public boolean login(String username, String password) {
        usList.removeAll(usList);
        String query = "SELECT * FROM Users";
        try {
            ResultSet rs = (ResultSet) CRUD_14411.query(query);
            while (rs.next()) {
                usList.add(new User(rs.getInt(2), rs.getString(3), rs.getString(4), rs.getString(5)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (User user : usList) {
            if (username.equals(user.getUsername()) && password.equals(user.getPassword())) {
                Username = user.getUsername();
                ViTri = user.getViTri();
                nvID = user.getNvId();
                System.out.println(Username);
                return true;
            }
        }
        return false;
    }

    public String getUsername() {
        return Username;
    }

    public String getViTri() {
        return ViTri;
    }
    
    public int getIDNv() {
        return nvID;
    }
}
