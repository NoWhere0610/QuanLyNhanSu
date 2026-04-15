package pro230.Model;

public class PhongBan {

    private int phongBanID;
    private int truongPhongID;
    private String tenPhongBan;
    private String moTaPhongBan;

    public PhongBan() {
    }

    public PhongBan(int phongBanID, int truongPhongID, String tenPhongBan, String moTaPhongBan) {
        this.phongBanID = phongBanID;
        this.truongPhongID = truongPhongID;
        this.tenPhongBan = tenPhongBan;
        this.moTaPhongBan = moTaPhongBan;
    }

    public PhongBan(int phongBanID, String tenPhongBan) {
        this.phongBanID = phongBanID;
        this.tenPhongBan = tenPhongBan;
    }

    public PhongBan(String tenPhongBan) {
        this.tenPhongBan = tenPhongBan;
    }

    public int getPhongBanID() {
        return phongBanID;
    }

    public void setPhongBanID(int phongBanID) {
        this.phongBanID = phongBanID;
    }

    public int getTruongPhongID() {
        return truongPhongID;
    }

    public void setTruongPhongID(int truongPhongID) {
        this.truongPhongID = truongPhongID;
    }

    public String getTenPhongBan() {
        return tenPhongBan;
    }

    public void setTenPhongBan(String tenPhongBan) {
        this.tenPhongBan = tenPhongBan;
    }

    public String getMoTaPhongBan() {
        return moTaPhongBan;
    }

    public void setMoTaPhongBan(String moTaPhongBan) {
        this.moTaPhongBan = moTaPhongBan;
    }

    @Override
    public String toString() {
        return "PhongBan{" + "phongBanID=" + phongBanID + ", truongPhongID=" + truongPhongID + ", tenPhongBan=" + tenPhongBan + ", moTaPhongBan=" + moTaPhongBan + '}';
    }
}
