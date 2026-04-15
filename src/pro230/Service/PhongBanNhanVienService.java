
package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pro230.CRUD.CRUD_14411;
import pro230.Model.NhanVien;
import pro230.Model.PhongBanNhanVien;


public class PhongBanNhanVienService {
    //Lay toan bo bang
    public List<PhongBanNhanVien> getArr() {
        String sql = """
                       SELECT *
                       FROM PhongBanNhanVien
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<PhongBanNhanVien> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new PhongBanNhanVien(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getString(4), rs.getString(5)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    public List<NhanVien> getNvTrongPb(int idPb) {
        try {
            String sql = """
                             SELECT nv.NhanVienID, TenNhanVien, SDT, Email, NgayTuyenVao
                             FROM PhongBanNhanVien pbnv INNER JOIN NhanVien nv
                             ON pbnv.NhanVienID = nv.NhanVienID
                             WHERE PhongBanID = ? AND TrangThai = N'Đang làm việc';
                         """;
            ResultSet rs = CRUD_14411.query(sql, idPb);
            List<NhanVien> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new NhanVien(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDate(5), "", ""));
            }
            return arr;
        } catch (SQLException ex) {

        }
        return null;
    }

    //Them 
    public void add(PhongBanNhanVien o) {
        String sql = """
                       INSERT INTO PhongBanNhanVien (PhongBanID, NhanVienID, MoTa, ViTri) VALUES
                       (?, ?, ?, ?)
                     """;
        CRUD_14411.update(sql, o.getPhongBanID(), o.getNhanVienID(), o.getMoTa(),o.getViTri());
    }

    //Sua
    public void update(PhongBanNhanVien o) {
        String sql = """
                       UPDATE PhongBanNhanVien
                       SET
                           [PhongBanID] = ?,
                           [NhanVienID] = ?,
                           [MoTa] = ?,
                           [ViTri] = ?
                       WHERE PBNhanVienID = ?
                     """;
        CRUD_14411.update(sql, o.getPhongBanID(), o.getNhanVienID(), o.getMoTa(),o.getViTri(), o.getPbNhanVienID());
    }

    //Xoa
    public void deleteNhanVienTrongPhongBan(int idPb, int idNv) {
        String sql = "DELETE FROM PhongBanNhanVien WHERE PhongBanID=? AND NhanVienID=?";
        CRUD_14411.update(sql, idPb, idNv);
    }
}
