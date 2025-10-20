public class Test {
    public static void main(String[] args) {
        // Tạo đối tượng sách
        SachGiaoTrinh sg = new SachGiaoTrinh("GT01", "Lap trinh Java", "Nguyen VVan A", 2020, 150, 50000);
        SachTieuThuyet st = new SachTieuThuyet("TT01", "Harry Potter", "J.K. Rowling", 2015, 80, 70000, true);
        // Tạo quản lý
        QuanLySach ql = new QuanLySach();
        ql.themSach(sg);
        ql.themSach(st);
        // Hiển thị danh sách
        ql.hienThiDanhSachSach();
        // Kiểm tra giao diện IKiemKe
        IKiemKe k1 = sg;
        IKiemKe k2 = st;
        System.out.println("\nKiem tra ton kho:");
        System.out.println("SSach giao trinh ton du? " + k1.kiemTraTonKho(100));
        System.out.println("SSach tieu thuyet ton du? " + k2.kiemTraTonKho(100));
        System.out.println("\nCCap nhat vi tri:");
        k1.capNhatViTri("Kho A1 - Ke 5");
        k2.capNhatViTri("Kho B2 - Ke 3");
        // CCap nhat so luong
        sg.capNhatSoLuong(120);
        System.out.println("\nSau khi cap nhat so luong:");
        sg.hienThiThongTin();
    }
}