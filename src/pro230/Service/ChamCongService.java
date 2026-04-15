package pro230.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import pro230.CRUD.CRUD_14411;
import pro230.Model.ChamCong;
import pro230.Model.NhanVien;
import pro230.Service.NhanVienService;

public class ChamCongService {

    private final NhanVienService nvService = new NhanVienService();
    private static final DateTimeFormatter SQL_DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public List<ChamCong> getArr() {
        String sql = "SELECT * FROM ChamCong";
        List<ChamCong> arr = new ArrayList<>();
        try (ResultSet rs = CRUD_14411.query(sql)) {
            while (rs.next()) {
                arr.add(new ChamCong(rs.getInt(1), rs.getInt(2), rs.getDate(3), rs.getString(4)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return arr;
    }

    public String getTenPB(int truongPhongID) {
        String sql = """
                    SELECT pb.TenPhongBan
                    FROM PhongBan pb
                    INNER JOIN PhongBanNhanVien pbnv ON pb.PhongBanID = pbnv.PhongBanID
                    INNER JOIN NhanVien nv ON nv.NhanVienID = pbnv.NhanVienID
                    WHERE nv.NhanVienID = ?
                    """;

        String tenPhongBan = "Không tìm thấy phòng ban";
        ResultSet rs = null;
        try {
            rs = CRUD_14411.query(sql, truongPhongID);
            if (rs.next()) {
                tenPhongBan = rs.getString(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tenPhongBan;
    }

    public String checkChamCongStatusForDate(int truongPhongID, LocalDate date) {
        String sqlDate = date.format(SQL_DATE_FORMATTER);
        List<NhanVien> nhanVienPB = nvService.getArr(truongPhongID);
        if (nhanVienPB == null || nhanVienPB.isEmpty()) {
            return "Không có NV";
        }
        int totalEmployees = nhanVienPB.size();

        if (totalEmployees == 0) {
            return "Không có NV";
        }
        StringBuilder placeHolders = new StringBuilder();
        for (int i = 0; i < totalEmployees; i++) {
            placeHolders.append("?");
            if (i < totalEmployees - 1) {
                placeHolders.append(",");
            }
        }

        String sql = "SELECT COUNT(*) FROM ChamCong WHERE NgayLamViec = ? AND NhanVienID IN (" + placeHolders.toString() + ")";

        List<Object> params = new ArrayList<>();
        params.add(sqlDate);
        for (NhanVien nv : nhanVienPB) {
            params.add(nv.getNhanVienID());
        }

        ResultSet rs = null;
        int count = 0;
        try {
            rs = CRUD_14411.query(sql, params.toArray());
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Lỗi truy vấn";
        }

        return (count > 0) ? "Đã chấm công" : "Chưa chấm công";
    }

    public Map<Integer, String> getChamCongForDate(LocalDate date, List<NhanVien> employees) {
        Map<Integer, String> existingAttendance = new HashMap<>();
        if (employees == null || employees.isEmpty()) {
            return existingAttendance;
        }

        String sqlDate = date.format(SQL_DATE_FORMATTER);
        StringBuilder placeHolders = new StringBuilder();
        List<Object> params = new ArrayList<>();
        params.add(sqlDate);

        for (int i = 0; i < employees.size(); i++) {
            placeHolders.append("?");
            params.add(employees.get(i).getNhanVienID());
            if (i < employees.size() - 1) {
                placeHolders.append(",");
            }
        }

        String sql = "SELECT NhanVienID, TrangThai FROM ChamCong WHERE NgayLamViec = ? AND NhanVienID IN (" + placeHolders.toString() + ")";

        ResultSet rs = null;
        try {
            rs = CRUD_14411.query(sql, params.toArray());
            while (rs.next()) {
                existingAttendance.put(rs.getInt("NhanVienID"), rs.getString("TrangThai"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return existingAttendance;
    }

    public void saveAttendanceChanges(Map<Integer, String> changes, String sqlDate) {
        String mergeSql = """
            MERGE ChamCong AS target
            USING (VALUES (?, ?, ?)) AS source (NhanVienID, NgayLamViec, TrangThai)
            ON target.NhanVienID = source.NhanVienID AND target.NgayLamViec = source.NgayLamViec
            WHEN MATCHED THEN
                UPDATE SET target.TrangThai = source.TrangThai
            WHEN NOT MATCHED THEN
                INSERT (NhanVienID, NgayLamViec, TrangThai)
                VALUES (source.NhanVienID, source.NgayLamViec, source.TrangThai);
        """;

        Connection connection = null;
        try {
            connection = CRUD_14411.getConnect();
            connection.setAutoCommit(false);
            for (Map.Entry<Integer, String> entry : changes.entrySet()) {
                int nhanVienID = entry.getKey();
                String trangThai = entry.getValue();
                CRUD_14411.update(mergeSql, nhanVienID, sqlDate, trangThai);
            }
            connection.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
