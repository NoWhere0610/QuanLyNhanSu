package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pro230.CRUD.CRUD_14411;
import pro230.Model.PhanCongCongViec;

public class PhanCongCongViecService {
    //Lay toan bo bang

    public List<PhanCongCongViec> getArr() {
        String sql = """
                       SELECT *
                       FROM PhanCongCongViec
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<PhanCongCongViec> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new PhanCongCongViec(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getDate(4), rs.getDate(5), rs.getString(6), rs.getString(7)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    public String getTenNv(int maPc) {
        try {
            String sql = """
                             SELECT TenNhanVien FROM 
                             PhanCongCongViec pc INNER JOIN NhanVien nv
                             ON pc.NhanVienID = nv.NhanVienID
                             WHERE PhanCongID = ?
                         """;
            ResultSet rs = CRUD_14411.query(sql, maPc);
            while (rs.next()) {
                return rs.getString(1);
            }
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    //Them 
    public void add(PhanCongCongViec o) {
        String sql = """
                       INSERT INTO PhanCongCongViec (NhanVienID, MoTaCongViec, NgayBatDau, NgayKetThuc, TrangThai, GhiChu) VALUES
                       (?, ?, ?, ?, ?, ?)
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getMoTaCongViec(), o.getNgayBatDau(), o.getNgayKetThuc(), o.getTrangThai(), o.getGhiChu());
    }

    //Sua
    public void update(PhanCongCongViec o) {
        String sql = """
                       UPDATE PhanCongCongViec
                       SET
                           [NhanVienID] = ?,
                           [MoTaCongViec] = ?,
                           [NgayBatDau] = ?,
                           [NgayKetThuc] = ?,
                           [TrangThai] = ?,
                           [GhiChu] = ?
                       WHERE PhanCongID = ?
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getMoTaCongViec(), o.getNgayBatDau(), o.getNgayKetThuc(), o.getTrangThai(), o.getGhiChu(), o.getPhanCongID());
    }

    //Xoa
    public void delete(int id) {
        String sql = "DELETE FROM PhanCongCongViec WHERE PhanCongID=?";
        CRUD_14411.update(sql, id);
    }
}
