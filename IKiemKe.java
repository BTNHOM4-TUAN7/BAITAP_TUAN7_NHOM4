public interface IKiemKe {
    /**
     * Kiem tra sach co du so luong toi thieu hay khong.
     * @param soLuongToiThieu So luong toi thieu can kiem tra.
     * @return true neu so luong hien tai >= soLuongToiThieu, nguoc lai la false.
     */
    boolean kiemTraTonKho(int soLuongToiThieu);

    /**
     * Cap nhat vi tri luu tru moi cua cuon sach.
     * @param viTriMoi Vi tri moi can cap nhat.
     */
    void capNhatViTri(String viTriMoi);
}