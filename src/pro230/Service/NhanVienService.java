package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pro230.CRUD.CRUD_14411;
import pro230.Model.NhanVien;

public class NhanVienService {

    //Lay toan bo bang
    public List<NhanVien> getArr() {
        String sql = """
                       SELECT * FROM NhanVien
                       WHERE TrangThai = N'Đang làm việc'
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<NhanVien> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new NhanVien(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getDate(5),
                        rs.getString(6),
                        rs.getString(7)
                ));

            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    public List<NhanVien> getArr(int id) {
        String sql = """
                       SELECT nv.*
                       FROM NhanVien nv
                       INNER JOIN PhongBanNhanVien pbnv ON nv.NhanVienID = pbnv.NhanVienID
                       INNER JOIN PhongBan pb ON pbnv.PhongBanID = pb.PhongBanID
                       INNER JOIN TruongPhong tp ON pb.PhongBanID = tp.PhongBanID
                       WHERE tp.NhanVienID = 
                     """ + id;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<NhanVien> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new NhanVien(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getDate(5),
                        rs.getString(6),
                        rs.getString(7)
                ));

            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    //Them 
    public void add(NhanVien o) {
        String sql = """
                        INSERT INTO NhanVien (TenNhanVien, SDT, Email, NgayTuyenVao, Img, TrangThai) VALUES
                        (?, ?, ?, ?, ?, ?)
                     """;
        CRUD_14411.update(sql, o.getTenNhanVien(), o.getSdt(), o.getEmail(), o.getNgayTuyen(), o.getImg(), o.getTrangThai());

    }

    //Sua
    public void update(NhanVien o) {
        String sql = """
                        UPDATE NhanVien
                        SET TenNhanVien = ?,
                            SDT = ?,
                            Email = ?,
                            NgayTuyenVao = ?, 
                            Img = ?,
                            TrangThai = ?
                        WHERE NhanVienID = ?
                     """;
        CRUD_14411.update(sql, o.getTenNhanVien(), o.getSdt(), o.getEmail(), o.getNgayTuyen(), o.getImg(), o.getTrangThai(), o.getNhanVienID());

    }

    //Xoa
    public void delete(int nhanVienID) {
        String sql = """
                        UPDATE NhanVien
                        SET TrangThai = N'Nghỉ việc'
                        WHERE NhanVienID = ?;
                     """;
        CRUD_14411.update(sql, nhanVienID);
    }
}
