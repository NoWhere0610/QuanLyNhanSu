package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pro230.CRUD.CRUD_14411;
import pro230.Model.TruongPhong;

public class TruongPhongSevice {
    //Lay toan bo bang

    public List<TruongPhong> getArr() {
        String sql = """
                       SELECT *
                       FROM TruongPhong
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<TruongPhong> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new TruongPhong(rs.getInt(1), rs.getInt(2), rs.getInt(3)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    //Them 
    public void add(TruongPhong o) {
        String sql = """
                       INSERT INTO TruongPhong (NhanVienID, PhongBanID) VALUES
                       (?, ?)
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getPhongBanID());
    }

    //Sua
    public void update(TruongPhong o) {
        String sql = """
                       UPDATE TruongPhong
                       SET
                           [NhanVienID] = ?,
                           [PhongBanID] = ?
                       WHERE TruongPhongID = ?
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getPhongBanID(), o.getTruongPhongID());
    }
    
    //Lay idPhongBan theo ID truong phong
    public int getIdPb(int idTruongPhong) {
        try {
            String sql = """
                             SELECT PhongBanID FROM TruongPhong 
                            WHERE TruongPhongID = ?;
                         """;
            ResultSet rs = CRUD_14411.query(sql, idTruongPhong);
            while (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException ex) {

        }
        return 0;
    }

    //Xoa
    public void delete(int id) {
        String sql = "DELETE FROM TruongPhong WHERE TruongPhongID=?";
        CRUD_14411.update(sql, id);
    }
}
