
package pro230.Model;

import java.util.Date;


public class DanhGia {
    private int danhGiaID;
    private int nhanVienID;
    private int truongPhongID;
    private Date ngayDanhGia;
    private String danhGia;
    private String binhLuan;

    public DanhGia() {
    }

    public DanhGia(int danhGiaID, int nhanVienID, int truongPhongID, Date ngayDanhGia, String danhGia, String binhLuan) {
        this.danhGiaID = danhGiaID;
        this.nhanVienID = nhanVienID;
        this.truongPhongID = truongPhongID;
        this.ngayDanhGia = ngayDanhGia;
        this.danhGia = danhGia;
        this.binhLuan = binhLuan;
    }

    public int getDanhGiaID() {
        return danhGiaID;
    }

    public void setDanhGiaID(int danhGiaID) {
        this.danhGiaID = danhGiaID;
    }

    public int getNhanVienID() {
        return nhanVienID;
    }

    public void setNhanVienID(int nhanVienID) {
        this.nhanVienID = nhanVienID;
    }

    public int getTruongPhongID() {
        return truongPhongID;
    }

    public void setTruongPhongID(int truongPhongID) {
        this.truongPhongID = truongPhongID;
    }

    public Date getNgayDanhGia() {
        return ngayDanhGia;
    }

    public void setNgayDanhGia(Date ngayDanhGia) {
        this.ngayDanhGia = ngayDanhGia;
    }

    public String getDanhGia() {
        return danhGia;
    }

    public void setDanhGia(String danhGia) {
        this.danhGia = danhGia;
    }

    public String getBinhLuan() {
        return binhLuan;
    }

    public void setBinhLuan(String binhLuan) {
        this.binhLuan = binhLuan;
    }

    @Override
    public String toString() {
        return "DanhGia{" + "danhGiaID=" + danhGiaID + ", nhanVienID=" + nhanVienID + ", truongPhongID=" + truongPhongID + ", ngayDanhGia=" + ngayDanhGia + ", danhGia=" + danhGia + ", binhLuan=" + binhLuan + '}';
    }
}
