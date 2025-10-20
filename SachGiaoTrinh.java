package Pack;

public class SachGiaoTrinh extends Sach implements IKiemKe {
    private String monHoc;
    private String capDo;

    public SachGiaoTrinh(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong, String monHoc, String capDo, double giaCoBan) {
            super(maSach, tieuDe, tacGia, namXuatBan, soLuong, giaCoBan);
            this.monHoc = monHoc;
            this.capDo = capDo;
    }

    String getMonHoc() {
        return monHoc;
    }
    void setMonHoc(String monHoc){
        this.monHoc = monHoc;
    }
    String getCapDo() {
        return this.capDo;
    }
    void setCapDo(String capDo){
        this.capDo = capDo;
    }

    public SachGiaoTrinh(){
            super();
    }

    @Override
    public double tinhGiaBan() {
        int soNamXuatBan = 2025 - getNamXuatBan();
        return getGiaCoBan() + (soNamXuatBan * 5000);
    }

    @Override
    public boolean kiemTraTonKho(int soLuongToiThieu) {
        return this.getSoLuong() >= soLuongToiThieu;
    }

    @Override
    public void capNhatViTri(String viTriMoi) {
        System.out.println("Da chuyen sach [" + getTieuDe() + "] den khu vuc: " + viTriMoi);
    }

     @Override
    public String toString() {
        return super.toString() +
               "Mon hoc: " + monHoc + "\n" +
               "Cap do: " + capDo + "\n" +
               "Gia ban uoc tinh: " + String.format("%,.0f", tinhGiaBan()) + " VND";
    }
}
