
package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pro230.CRUD.CRUD_14411;
import pro230.Model.DanhGia;



public class DanhGiaService {
    //Lay toan bo bang
    public List<DanhGia> getArr() {
        String sql = """
                       SELECT *
                       FROM DanhGia
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<DanhGia> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new DanhGia(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getDate(4), rs.getString(5), rs.getString(6)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    //Them 
    public void add(DanhGia o) {
        String sql = """
                       INSERT INTO DanhGia (NhanVienID, TruongPhongID, NgayDanhGia, DanhGia, BinhLuan) VALUES
                       (?, ?, ?, ?, ?)
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getTruongPhongID(), o.getNgayDanhGia(), o.getDanhGia(), o.getBinhLuan());
    }

    //Sua
    public void update(DanhGia o) {
        String sql = """
                       UPDATE DanhGia
                       SET
                           [NhanVienID] = ?,
                           [TruongPhongID] = ?,
                           [NgayDanhGia] = ?,
                           [DanhGia] = ?,
                           [BinhLuan] = ?
                       WHERE DanhGiaID = ?
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getTruongPhongID(), o.getNgayDanhGia(), o.getDanhGia(), o.getBinhLuan(),o.getDanhGiaID());
    }

    //Xoa
    public void delete(int id) {
        String sql = "DELETE FROM DanhGia WHERE DanhGiaID=?";
        CRUD_14411.update(sql, id);
    }
    

}
