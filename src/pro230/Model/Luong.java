package pro230.Model;

public class Luong {
    private int luongID;
    private int nhanVienID;
    private double luongTheoThang;
    private double luongThuong;
    private double luongCoSo;
    private double thuongSanPham;
    private double luongTong;
    private String trangThai;

    public Luong() {
    }

    public Luong(int luongID, int nhanVienID, double luongTheoThang, double luongThuong, double luongCoSo, double thuongSanPham, double luongTong, String trangThai) {
        this.luongID = luongID;
        this.nhanVienID = nhanVienID;
        this.luongTheoThang = luongTheoThang;
        this.luongThuong = luongThuong;
        this.luongCoSo = luongCoSo;
        this.thuongSanPham = thuongSanPham;
        this.luongTong = luongTong;
        this.trangThai = trangThai;
    }

    
    public int getLuongID() {
        return luongID;
    }

    public void setLuongID(int luongID) {
        this.luongID = luongID;
    }

    public int getNhanVienID() {
        return nhanVienID;
    }

    public void setNhanVienID(int nhanVienID) {
        this.nhanVienID = nhanVienID;
    }

    public double getLuongTheoThang() {
        return luongTheoThang;
    }

    public void setLuongTheoThang(double luongTheoThang) {
        this.luongTheoThang = luongTheoThang;
    }

    public double getLuongThuong() {
        return luongThuong;
    }

    public void setLuongThuong(double luongThuong) {
        this.luongThuong = luongThuong;
    }

    public double getLuongCoSo() {
        return luongCoSo;
    }

    public void setLuongCoSo(double luongCoSo) {
        this.luongCoSo = luongCoSo;
    }

    public double getThuongSanPham() {
        return thuongSanPham;
    }

    public void setThuongSanPham(double thuongSanPham) {
        this.thuongSanPham = thuongSanPham;
    }

    public double getLuongTong() {
        return luongTong;
    }

    public void setLuongTong(double luongTong) {
        this.luongTong = luongTong;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    @Override
    public String toString() {
        return "Luong{" + "luongID=" + luongID + ", nhanVienID=" + nhanVienID + ", luongTheoThang=" + luongTheoThang + ", luongThuong=" + luongThuong + ", luongCoSo=" + luongCoSo + ", thuongSanPham=" + thuongSanPham + ", luongTong=" + luongTong + ", trangThai=" + trangThai + '}';
    }
    
    
}
