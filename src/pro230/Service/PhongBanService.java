package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pro230.CRUD.CRUD_14411;
import pro230.Model.PhongBan;

public class PhongBanService {

    //Lay toan bo bang
    public List<PhongBan> getArr(int idTp) {
        String sql = """
                       SELECT *
                       FROM PhongBan 
                       WHERE TruongPhongID = ?
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql, idTp);) {
            List<PhongBan> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new PhongBan(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }
    
    public List<PhongBan> getArr() {
        String sql = """
                       SELECT *
                       FROM PhongBan 
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<PhongBan> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new PhongBan(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    //Them 
    public void add(PhongBan o) {
        String sql = """
                       INSERT INTO PhongBan (TruongPhongID, TenPhongBan, MoTaPhongBan) VALUES
                       (?, ?, ?)
                     """;
        CRUD_14411.update(sql, o.getTruongPhongID(), o.getTenPhongBan(), o.getMoTaPhongBan());
    }

    //Sua
    public void update(PhongBan o) {
        String sql = """
                       UPDATE PhongBan
                       SET
                           [TruongPhongID] = ?,
                           [TenPhongBan] = ?,
                           [MoTaPhongBan] = ?
                       WHERE PhongBanID = ?
                     """;
        CRUD_14411.update(sql, o.getTruongPhongID(), o.getTenPhongBan(), o.getMoTaPhongBan(), o.getPhongBanID());
    }

    //Xoa
    public void delete(int id) {
        String sql = """
                     DELETE FROM PhongBanNhanVien WHERE PhongBanID = ?;
                     DELETE FROM TruongPhong WHERE PhongBanID = ?;
                     DELETE FROM PhongBan WHERE PhongBanID = ?;
                     """;
        CRUD_14411.update(sql, id, id, id);
    }
}
