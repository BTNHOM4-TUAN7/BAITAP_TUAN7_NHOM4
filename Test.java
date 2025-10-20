public class Test {
    public static void main(String[] args) {
        QuanLySach ql = new QuanLySach();

        // Tao doi tuong SachGiaoTrinh va SachTieuThuyet voi gia co ban
        SachGiaoTrinh sg1 = new SachGiaoTrinh("GT01", "Giai tich 1", "Nguyen Van A", 2022, 10, 50000, "Toan hoc", "Dai hoc");
        SachTieuThuyet st1 = new SachTieuThuyet("TT01", "Harry Potter", "J.K. Rowling", 2010, 3, 120000, "Ky ao", true);

        // Them sach vao quan ly
        ql.themSach(sg1);
        ql.themSach(st1);

        // Hien thi danh sach de kiem tra ket qua tinh gia
        System.out.println("--- Danh sach sach ban dau ---");
        ql.hienThiDanhSach();

        // Kiem tra chuc nang cua giao dien IKiemKe
        System.out.println("\n--- Kiem tra chuc nang giao dien IKiemKe ---");

        // Tao mot doi tuong IKiemKe tham chieu den mot doi tuong SachGiaoTrinh
        IKiemKe kiemKe = sg1;

        // Goi phuong thuc kiem tra ton kho
        int soLuongCanKiemTra = 5;
        boolean duSoLuong = kiemKe.kiemTraTonKho(soLuongCanKiemTra);
        System.out.println("Kiem tra sach '" + sg1.getTieuDe() + "' co du so luong toi thieu (" + soLuongCanKiemTra + ") hay khong? -> " + (duSoLuong ? "Co" : "Khong"));
        
        // Goi phuong thuc cap nhat vi tri
        kiemKe.capNhatViTri("Kho A1-Ke 5");
    }
}