package Pack;

public class Test {
    public static void main(String[] args) {
        
        QuanLySach qlSach = new QuanLySach();

        SachTieuThuyet tt1 = new SachTieuThuyet("002", "Dac nhan tam", "Dale Carnegie", 1936, 10, "Self-help", true, 45000);
        SachGiaoTrinh gt1 = new SachGiaoTrinh("003", "Mang may tinh", "Andrew S. Tanenbaum", 2020, 7, "Computer Network", "University", 60000);

        qlSach.themSach(tt1);
        qlSach.themSach(gt1);

        System.out.println("---DANH SACH---");
        qlSach.hienThiTatCa();

        System.out.println("\n--- KIEM TRA GIAO DIEN IKIEMKE ---");
        IKiemKe kiemKe = tt1;

        int soLuongCanKiemTra = 5;
        boolean duSoLuong = kiemKe.kiemTraTonKho(soLuongCanKiemTra);
        System.out.println("Kiem tra sach '" + gt1.getTieuDe() + "' co du so luong toi thieu (" + soLuongCanKiemTra + ") hay khong? -> " + (duSoLuong ? "Co" : "Khong"));


        kiemKe.capNhatViTri("Kho A1-Ke 5");
    }
}