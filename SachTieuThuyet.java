

public class Novel extends Book {
    private String theLoai;
    private boolean laSachSeries;

    public Novel(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong, double giaCoBan, String theLoai, boolean laSachSeries) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, giaCoBan);
        this.theLoai = theLoai;
        this.laSachSeries = laSachSeries;
    }

    public String getTheLoai() { return theLoai; }
    public void setTheLoai(String theLoai) { this.theLoai = theLoai; }

    public boolean isLaSachSeries() { return laSachSeries; }
    public void setLaSachSeries(boolean laSachSeries) { this.laSachSeries = laSachSeries; }

    @Override
    public double tinhGiaBan() {
        if (laSachSeries)
            return this.giaCoBan + 15000;
        else
            return this.giaCoBan;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", The loai: " + theLoai +
                ", La series: " + (laSachSeries ? "Có" : "Không") +
                ", Gia ban: " + tinhGiaBan();
    }
}
