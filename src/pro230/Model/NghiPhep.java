package pro230.Model;

import java.util.Date;

public class NghiPhep {

    private int nghiPhepID;
    private int nhanVienID;
    private Date ngayBatDau;
    private Date ngayKetThuc;
    private String loaiNghiPhep;
    private String liDo;
    private String trangThai;
    private Date ngayNopDon;
    private String nguoiChapThuan;
    private Date ngayChapThuan;

    public NghiPhep() {
    }

    public NghiPhep(int nghiPhepID, int nhanVienID, Date ngayBatDau, Date ngayKetThuc, String loaiNghiPhep, String liDo, String trangThai, Date ngayNopDon, String nguoiChapThuan, Date ngayChapThuan) {
        this.nghiPhepID = nghiPhepID;
        this.nhanVienID = nhanVienID;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.loaiNghiPhep = loaiNghiPhep;
        this.liDo = liDo;
        this.trangThai = trangThai;
        this.ngayNopDon = ngayNopDon;
        this.nguoiChapThuan = nguoiChapThuan;
        this.ngayChapThuan = ngayChapThuan;
    }

    public int getNghiPhepID() {
        return nghiPhepID;
    }

    public void setNghiPhepID(int nghiPhepID) {
        this.nghiPhepID = nghiPhepID;
    }

    public int getNhanVienID() {
        return nhanVienID;
    }

    public void setNhanVienID(int nhanVienID) {
        this.nhanVienID = nhanVienID;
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

    public String getLoaiNghiPhep() {
        return loaiNghiPhep;
    }

    public void setLoaiNghiPhep(String loaiNghiPhep) {
        this.loaiNghiPhep = loaiNghiPhep;
    }

    public String getLiDo() {
        return liDo;
    }

    public void setLiDo(String liDo) {
        this.liDo = liDo;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public Date getNgayNopDon() {
        return ngayNopDon;
    }

    public void setNgayNopDon(Date ngayNopDon) {
        this.ngayNopDon = ngayNopDon;
    }

    public String getNguoiChapThuan() {
        return nguoiChapThuan;
    }

    public void setNguoiChapThuan(String nguoiChapThuan) {
        this.nguoiChapThuan = nguoiChapThuan;
    }

    public Date getNgayChapThuan() {
        return ngayChapThuan;
    }

    public void setNgayChapThuan(Date ngayChapThuan) {
        this.ngayChapThuan = ngayChapThuan;
    }

    @Override
    public String toString() {
        return "NghiPhep{" + "nghiPhepID=" + nghiPhepID + ", nhanVienID=" + nhanVienID + ", ngayBatDau=" + ngayBatDau + ", ngayKetThuc=" + ngayKetThuc + ", loaiNghiPhep=" + loaiNghiPhep + ", liDo=" + liDo + ", trangThai=" + trangThai + ", ngayNopDon=" + ngayNopDon + ", nguoiChapThuan=" + nguoiChapThuan + ", ngayChapThuan=" + ngayChapThuan + '}';
    }
}
