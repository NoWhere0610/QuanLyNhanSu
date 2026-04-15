package pro230.Model;

import java.util.Date;

public class NhanVien {

    private int nhanVienID;
    private String tenNhanVien;
    private String sdt;
    private String email;
    private Date ngayTuyen;
    private String img;
    private String trangThai;
    private double luongTong;

    public NhanVien() {
    }

    public NhanVien(int nhanVienID, String tenNhanVien, String sdt, String email, Date ngayTuyen, String img, String trangThai, double luongTong) {
        this.nhanVienID = nhanVienID;
        this.tenNhanVien = tenNhanVien;
        this.sdt = sdt;
        this.email = email;
        this.ngayTuyen = ngayTuyen;
        this.img = img;
        this.trangThai = trangThai;
        this.luongTong = luongTong;
    }

    public NhanVien(int nhanVienID, String tenNhanVien, String sdt, String email, Date ngayTuyen, String img, String trangThai) {
        this.nhanVienID = nhanVienID;
        this.tenNhanVien = tenNhanVien;
        this.sdt = sdt;
        this.email = email;
        this.ngayTuyen = ngayTuyen;
        this.img = img;
        this.trangThai = trangThai;
    }

    public int getNhanVienID() {
        return nhanVienID;
    }

    public void setNhanVienID(int nhanVienID) {
        this.nhanVienID = nhanVienID;
    }

    public String getTenNhanVien() {
        return tenNhanVien;
    }

    public void setTenNhanVien(String tenNhanVien) {
        this.tenNhanVien = tenNhanVien;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getNgayTuyen() {
        return ngayTuyen;
    }

    public void setNgayTuyen(Date ngayTuyen) {
        this.ngayTuyen = ngayTuyen;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public double getLuongTong() {
        return luongTong;
    }

    public void setLuongTong(double luongTong) {
        this.luongTong = luongTong;
    }

}
