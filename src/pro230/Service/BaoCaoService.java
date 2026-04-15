package pro230.Service;

import pro230.CRUD.CRUD_14411;
import pro230.Model.NhanVien;

import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import pro230.Model.PhongBan;

public class BaoCaoService {

    public List<NhanVien> getAllNhanVien() {
        List<NhanVien> list = new ArrayList<>();
        try {
            String sql = """
                         SELECT nv.*, l.LuongTong
                         FROM NhanVien nv
                         LEFT JOIN Luong l ON nv.NhanVienID = l.NhanVienID
                         """;
            ResultSet rs = CRUD_14411.query(sql);
            while (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setNhanVienID(rs.getInt("NhanVienID"));
                nv.setTenNhanVien(rs.getString("TenNhanVien"));
                nv.setSdt(rs.getString("SDT"));
                nv.setEmail(rs.getString("Email"));
                nv.setNgayTuyen(rs.getDate("NgayTuyenVao"));
                nv.setTrangThai(rs.getString("TrangThai"));
                nv.setLuongTong(rs.getDouble("LuongTong"));
                list.add(nv);
            }
            rs.getStatement().getConnection().close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public int getTongSoNhanVien() {
        try {
            String sql = "SELECT COUNT(*) FROM NhanVien";
            ResultSet rs = CRUD_14411.query(sql);
            if (rs.next()) {
                int result = rs.getInt(1);
                rs.getStatement().getConnection().close();
                return result;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getNhanVienMoiTrongThangNay() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.DAY_OF_MONTH, 1);
            Date startOfMonth = new Date(calendar.getTimeInMillis());

            String sql = "SELECT COUNT(*) FROM NhanVien WHERE NgayTuyenVao >= ?";
            ResultSet rs = CRUD_14411.query(sql, startOfMonth);
            if (rs.next()) {
                int result = rs.getInt(1);
                rs.getStatement().getConnection().close();
                return result;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<PhongBan> getAllPhongBan() {
        List<PhongBan> list = new ArrayList<>();
        String sql = "SELECT PhongBanID, TenPhongBan FROM PhongBan";

        try (ResultSet rs = CRUD_14411.query(sql);) {
            while (rs.next()) {
                list.add(new PhongBan(rs.getInt("PhongBanID"), rs.getString("TenPhongBan")));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
        }
        return list;
    }

    public List<NhanVien> getNhanVienTheoPhongBan(int phongBanID) {
        List<NhanVien> list = new ArrayList<>();
        String sql = """
                        SELECT nv.*, l.LuongTong
                        FROM NhanVien nv
                        JOIN PhongBanNhanVien pb_nv ON nv.NhanVienID = pb_nv.NhanVienID
                        LEFT JOIN Luong l ON nv.NhanVienID = l.NhanVienID
                        WHERE pb_nv.PhongBanID = ?
                    """;

        try (ResultSet rs = CRUD_14411.query(sql, phongBanID);) {
            while (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setNhanVienID(rs.getInt("NhanVienID"));
                nv.setTenNhanVien(rs.getString("TenNhanVien"));
                nv.setSdt(rs.getString("SDT"));
                nv.setEmail(rs.getString("Email"));
                nv.setNgayTuyen(rs.getDate("NgayTuyenVao"));
                nv.setTrangThai(rs.getString("TrangThai"));
                nv.setLuongTong(rs.getInt("LuongTong"));
                list.add(nv);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
