
package pro230.Model;

import java.util.Date;


public class PhanCongCongViec {
    private int phanCongID;
    private int nhanVienID;
    private String moTaCongViec;
    private Date ngayBatDau;
    private Date ngayKetThuc;
    private String trangThai;
    private String ghiChu;

    public PhanCongCongViec() {
    }

    public PhanCongCongViec(int phanCongID, int nhanVienID, String moTaCongViec, Date ngayBatDau, Date ngayKetThuc, String trangThai, String ghiChu) {
        this.phanCongID = phanCongID;
        this.nhanVienID = nhanVienID;
        this.moTaCongViec = moTaCongViec;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.trangThai = trangThai;
        this.ghiChu = ghiChu;
    }

    public int getPhanCongID() {
        return phanCongID;
    }

    public void setPhanCongID(int phanCongID) {
        this.phanCongID = phanCongID;
    }

    public int getNhanVienID() {
        return nhanVienID;
    }

    public void setNhanVienID(int nhanVienID) {
        this.nhanVienID = nhanVienID;
    }

    public String getMoTaCongViec() {
        return moTaCongViec;
    }

    public void setMoTaCongViec(String moTaCongViec) {
        this.moTaCongViec = moTaCongViec;
    }

    public Date getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(Date ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public Date getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(Date ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    @Override
    public String toString() {
        return "PhanCongCongViec{" + "phanCongID=" + phanCongID + ", nhanVienID=" + nhanVienID + ", moTaCongViec=" + moTaCongViec + ", ngayBatDau=" + ngayBatDau + ", ngayKetThuc=" + ngayKetThuc + ", trangThai=" + trangThai + ", ghiChu=" + ghiChu + '}';
    }
}
