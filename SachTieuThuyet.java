package Pack;

public class SachTieuThuyet extends Sach implements IKiemKe {
        private String theLoai;
        private Boolean laSachSerie;

        public SachTieuThuyet(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong, String theLoai, Boolean laSachSerie, double giaCoBan) {
            super(maSach, tieuDe, tacGia, namXuatBan, soLuong,giaCoBan);
            this.theLoai = theLoai;
            this.laSachSerie = laSachSerie;
        }

        String getTheLoai() {
            return theLoai;
        }
        void setTheLoai(String theLoai){
            this.theLoai = theLoai;
        }
        Boolean getlaSachSerie() {
            return this.laSachSerie;
        }
        void setlaSachSerie(Boolean laSachSerie){
            this.laSachSerie = laSachSerie;
        }

        public SachTieuThuyet(){
            super();
        }

        @Override
        public double tinhGiaBan() {
            return getGiaCoBan() + (laSachSerie ? 15000 : 0);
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
                "The loai: " + theLoai + "\n" +
                "La sach series: " + (laSachSerie ? "Co" : "Khong") + "\n" +
                "Gia ban: " + String.format("%,.0f", tinhGiaBan()) + " VND";
        }
}