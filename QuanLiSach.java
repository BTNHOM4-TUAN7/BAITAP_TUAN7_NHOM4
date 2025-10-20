

import java.util.ArrayList;

public class BookManager {
    private ArrayList<Book> dsSach;

    public BookManager() {
        dsSach = new ArrayList<>();
    }

    public void themSach(Book b) {
        dsSach.add(b);
    }

    public void hienThiTatCa() {
        System.out.println("===== DANH SÁCH SÁCH =====");
        for (Book b : dsSach) {
            System.out.println(b);
        }
    }
}
