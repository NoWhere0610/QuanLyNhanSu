package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pro230.CRUD.CRUD_14411;
import pro230.Model.Luong;


public class LuongService {
    //Lay toan bo bang
    public List<Luong> getArr() {
        String sql = """
                       SELECT *
                       FROM Luong
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<Luong> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new Luong(rs.getInt(1), rs.getInt(2), rs.getDouble(3), rs.getDouble(4), rs.getDouble(5), rs.getDouble(6), rs.getDouble(7), rs.getString(8)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }
    
    public Luong getLuong(int idNV) {
        try {
            String sql = """
                             SELECT * FROM Luong 
                            WHERE NhanVienID = ?;
                         """;
            ResultSet rs = CRUD_14411.query(sql, idNV);
            while (rs.next()) {
                return new Luong(rs.getInt(1), rs.getInt(2), rs.getDouble(3), rs.getDouble(4), rs.getDouble(5), rs.getDouble(6), rs.getDouble(7), rs.getString(8));
            }
        } catch (SQLException ex) {

        }
        return null;
    }

    //Them 
    public void add(Luong o) {
        String sql = """
                       INSERT INTO Luong (NhanVienID, LuongTheoThang, LuongThuong, LuongCoSo, ThuongSanPham, LuongTong, TrangThai) VALUES
                       (?, ?, ?, ?, ?, ?, ?)
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getLuongTheoThang(), o.getLuongThuong(), o.getLuongCoSo(), o.getThuongSanPham(), o.getLuongTong(), o.getTrangThai());
    }

    //Sua
    public void update(Luong o) {
        String sql = """
                       UPDATE Luong
                       SET
                           [NhanVienID] = ?,
                           [LuongTheoThang] = ?,
                           [LuongThuong] = ?,
                           [LuongCoSo] = ?,
                           [ThuongSanPham] = ?,
                           [LuongTong] = ?,
                           [TrangThai] = ?
                       WHERE LuongID = ?
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getLuongTheoThang(), o.getLuongThuong(), o.getLuongCoSo(), o.getThuongSanPham(), o.getLuongTong(), o.getTrangThai(), o.getLuongID());
    }

    //Xoa
    public void delete(int id) {
        String sql = "DELETE FROM Luong WHERE LuongID=?";
        CRUD_14411.update(sql, id);
    }
}
