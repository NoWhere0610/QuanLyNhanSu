
package pro230.Model;


public class PhongBanNhanVien {
    private int pbNhanVienID;
    private int phongBanID;
    private int nhanVienID;
    private String moTa;
    private String viTri;

    public PhongBanNhanVien() {
    }

    public PhongBanNhanVien(int pbNhanVienID, int phongBanID, int nhanVienID, String moTa, String viTri) {
        this.pbNhanVienID = pbNhanVienID;
        this.phongBanID = phongBanID;
        this.nhanVienID = nhanVienID;
        this.moTa = moTa;
        this.viTri = viTri;
    }

    public int getPbNhanVienID() {
        return pbNhanVienID;
    }

    public void setPbNhanVienID(int pbNhanVienID) {
        this.pbNhanVienID = pbNhanVienID;
    }

    public int getPhongBanID() {
        return phongBanID;
    }

    public void setPhongBanID(int phongBanID) {
        this.phongBanID = phongBanID;
    }

    public int getNhanVienID() {
        return nhanVienID;
    }

    public void setNhanVienID(int nhanVienID) {
        this.nhanVienID = nhanVienID;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getViTri() {
        return viTri;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }

    @Override
    public String toString() {
        return "PhongBanNhanVien{" + "pbNhanVienID=" + pbNhanVienID + ", phongBanID=" + phongBanID + ", nhanVienID=" + nhanVienID + ", moTa=" + moTa + ", viTri=" + viTri + '}';
    }
}
