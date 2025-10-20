

public class Main {
    public static void main(String[] args) {
        BookManager ql = new BookManager();

        Textbook gt = new Textbook("GT01", "Giao trinh Java", "Nguyen Van A", 2020, 100, 60000, "Lap trinh", "Dai hoc");
        Novel tt1 = new Novel("TT01", "Harry Potter", "J.K. Rowling", 2018, 50, 90000, "Phieu luu", true);
        Novel tt2 = new Novel("TT02", "Nha gia kim", "Paulo Coelho", 2023, 30, 70000, "Triet ly", false);

        ql.themSach(gt);
        ql.themSach(tt1);
        ql.themSach(tt2);

        ql.hienThiTatCa();
    }
}
