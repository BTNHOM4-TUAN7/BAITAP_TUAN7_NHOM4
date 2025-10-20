public abstract class Sach {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;
    private double giaCoBan;
    // Constructor
    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong, double giaCoBan) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        this.namXuatBan = namXuatBan;
        this.soLuong = soLuong;
        this.giaCoBan = giaCoBan;
    }
    // Getter và Setter
    public String getMaSach() { return maSach; }
    public String getTieuDe() { return tieuDe; }
    public String getTacGia() { return tacGia; }
    public int getNamXuatBan() { return namXuatBan; }
    public int getSoLuong() { return soLuong; }
    public double getGiaCoBan() { return giaCoBan; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
    public void setGiaCoBan(double giaCoBan) { this.giaCoBan = giaCoBan; }
    // Cập nhật số lượng
    public void capNhatSoLuong(int soLuongMoi) {
        this.soLuong = soLuongMoi;
    }
    // Phương thức hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Tieu de: " + tieuDe);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("So luong: " + soLuong);
        System.out.println("Gia co ban: " + giaCoBan + " VND");
    }
    //Phương thức trừu tượng để tính giá bán
    public abstract double tinhGiaBan();
    // Ghi đè toString()
    @Override
    public String toString() {
        return "Ma sch: " + maSach +
               ", Tieu de: " + tieuDe +
               ", Tac gia: " + tacGia +
               ", Nam XB: " + namXuatBan +
               ", So luong: " + soLuong +
               ", Gia ban uoc tinh: " + tinhGiaBan() + " VND";
    }
}