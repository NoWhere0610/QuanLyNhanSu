package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pro230.CRUD.CRUD_14411;
import pro230.Model.User;

public class UserService {

    //Lay toan bo bang
    public List<User> getArr() {
        String sql = """
                       SELECT *
                       FROM Users
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<User> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new User(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4), rs.getString(5)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    public String getUser(int idNv) {
        try {
            String sql = """
                             SELECT TenNhanVien FROM NhanVien 
                            WHERE NhanVienID = ?;
                         """;
            ResultSet rs = CRUD_14411.query(sql, idNv);
            while (rs.next()) {
                return rs.getString(1);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
        return null;
    }

    //Them 
    public void add(User o) {
        String sql = """
                       INSERT INTO Users (NhanVienID, TenTaiKhoan, MatKhau, ViTri) VALUES
                       (?, ?, ?, ?)
                     """;
        CRUD_14411.update(sql, o.getNvId(),o.getUsername(), o.getPassword(), o.getViTri());
    }

    //Sua
    public void update(User o) {
        String sql = """
                       UPDATE Users
                       SET 
                           [NhanVienID] = ?,
                           [TenTaiKhoan] = ?,
                           [MatKhau] = ?,
                           [ViTri] = ?
                       WHERE UserID = ?
                     """;
        CRUD_14411.update(sql, o.getNvId(),o.getUsername(),  o.getPassword(), o.getViTri(), o.getUserId());
    }

    //Xoa
    public void delete(int id) {
        String sql = "DELETE FROM Users WHERE UserID=?";
        CRUD_14411.update(sql, id);
    }
}
