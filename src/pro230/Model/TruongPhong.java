package pro230.Model;

public class TruongPhong {

    private int truongPhongID;
    private int nhanVienID;
    private int phongBanID;

    public TruongPhong() {
    }

    public TruongPhong(int truongPhongID, int nhanVienID, int phongBanID) {
        this.truongPhongID = truongPhongID;
        this.nhanVienID = nhanVienID;
        this.phongBanID = phongBanID;
    }

    public int getTruongPhongID() {
        return truongPhongID;
    }

    public void setTruongPhongID(int truongPhongID) {
        this.truongPhongID = truongPhongID;
    }

    public int getNhanVienID() {
        return nhanVienID;
    }

    public void setNhanVienID(int nhanVienID) {
        this.nhanVienID = nhanVienID;
    }

    public int getPhongBanID() {
        return phongBanID;
    }

    public void setPhongBanID(int phongBanID) {
        this.phongBanID = phongBanID;
    }

    @Override
    public String toString() {
        return "TruongPhong{" + "truongPhongID=" + truongPhongID + ", nhanVienID=" + nhanVienID + ", phongBanID=" + phongBanID + '}';
    }
}
