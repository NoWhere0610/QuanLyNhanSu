package pro230.Model;

import java.util.Date;

public class ChamCong {
    private int chamCongID;
    private int nhanVienID;
    private Date ngayLamViec;
    private String trangThai;
    
    public ChamCong() {
    }

    public ChamCong(int chamCongID, int nhanVienID, Date ngayLamViec, String trangThai) {
        this.chamCongID = chamCongID;
        this.nhanVienID = nhanVienID;
        this.ngayLamViec = ngayLamViec;
        this.trangThai = trangThai;
    }


    public int getChamCongID() {
        return chamCongID;
    }

    public void setChamCongID(int chamCongID) {
        this.chamCongID = chamCongID;
    }

    public int getNhanVienID() {
        return nhanVienID;
    }

    public void setNhanVienID(int nhanVienID) {
        this.nhanVienID = nhanVienID;
    }

    public Date getNgayLamViec() {
        return ngayLamViec;
    }

    public void setNgayLamViec(Date ngayLamViec) {
        this.ngayLamViec = ngayLamViec;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    
}
