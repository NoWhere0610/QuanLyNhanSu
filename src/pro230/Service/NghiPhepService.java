package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import pro230.CRUD.CRUD_14411;
import pro230.Model.NghiPhep;

public class NghiPhepService {

    //Lay toan bo bang
    public List<NghiPhep> getArr() {
        String sql = """
                       SELECT *
                       FROM NghiPhep
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql);) {
            List<NghiPhep> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new NghiPhep(rs.getInt(1), rs.getInt(2), rs.getDate(3), rs.getDate(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getDate(8), rs.getString(9), rs.getDate(10)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }
    
    public List<NghiPhep> getNvNghiPhep(int idNv) {
        String sql = """
                       SELECT * FROM NghiPhep
                       WHERE NhanVienID = ?
                     """;
        try ( ResultSet rs = CRUD_14411.query(sql, idNv);) {
            List<NghiPhep> arr = new ArrayList<>();
            while (rs.next()) {
                arr.add(new NghiPhep(rs.getInt(1), rs.getInt(2), rs.getDate(3), rs.getDate(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getDate(8), rs.getString(9), rs.getDate(10)));
            }
            return arr;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }
    
    public String getTenNv(int maNV) {
        try {
            String sql = """
                             SELECT TenNhanVien FROM NghiPhep np
                             INNER JOIN NhanVien nv ON np.NhanVienID = nv.NhanVienID
                             WHERE np.NhanVienID = ?
                         """;
            ResultSet rs = CRUD_14411.query(sql, maNV);
            while (rs.next()) {
                return rs.getString(1);
            }
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return null;
    }

    //Them 
    public void add(NghiPhep o) {
        String sql = """
                       INSERT INTO NghiPhep (NhanVienID, NgayBatDau, NgayKetThuc, LoaiNghiPhep, LiDo, TrangThai, NgayNopDon, NguoiChapThuan, NgayChapThuan) VALUES
                       (?, ?, ?, ?, ?, ?, ?, ?, ?)
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getNgayBatDau(), o.getNgayKetThuc(), o.getLoaiNghiPhep(), o.getLiDo(), o.getTrangThai(), o.getNgayNopDon(), o.getNguoiChapThuan(), o.getNgayChapThuan());
    }

    //Sua
    public void update(NghiPhep o) {
        String sql = """
                       UPDATE NghiPhep
                       SET
                           [NhanVienID] = ?,
                           [NgayBatDau] = ?,
                           [NgayKetThuc] = ?,
                           [LoaiNghiPhep] = ?,
                           [LiDo] = ?,
                           [TrangThai] = ?,
                           [NgayNopDon] = ?,
                           [NguoiChapThuan] = ?,
                           [NgayChapThuan] = ?
                       WHERE NghiPhepID = ?
                     """;
        CRUD_14411.update(sql, o.getNhanVienID(), o.getNgayBatDau(), o.getNgayKetThuc(), o.getLoaiNghiPhep(), o.getLiDo(), o.getTrangThai(), o.getNgayNopDon(), o.getNguoiChapThuan(), o.getNgayChapThuan());
    }
    
    public void chapThuan(int nghiPhepID, String nguoiChapThuan, Date ngayChapThuan) {
        String sql = """
                       UPDATE NghiPhep
                       SET
                           [TrangThai] = N'Đã Duyệt',
                           [NguoiChapThuan] = ?,
                           [NgayChapThuan] = ?
                       WHERE NghiPhepID = ?
                     """;
        CRUD_14411.update(sql, nguoiChapThuan, ngayChapThuan, nghiPhepID);
    }
   

    //Xoa
    public void delete(int id) {
        String sql = "DELETE FROM NghiPhep WHERE NghiPhepID=?";
        CRUD_14411.update(sql, id);
    }
}
