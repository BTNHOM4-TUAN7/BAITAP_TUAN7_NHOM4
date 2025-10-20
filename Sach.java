package Pack;
public abstract class Sach {
		private String maSach;
		private String tieuDe;
		private String tacGia;
		private int namXuatBan;
		private int soLuong;
		private double giaCoBan;
		
		public Sach() {
		}

		public Sach(String maSach, String tieuDe, String tacGia,int namXuatBan, int soLuong, double giaCoBan) {
			this.maSach=maSach;
			this.tieuDe=tieuDe;
			this.tacGia=tacGia;
			this.namXuatBan=namXuatBan;
			this.soLuong=soLuong;
			this.giaCoBan=giaCoBan;
		}
		public String getMaSach() { 
			return maSach; 
		}
		public String getTieuDe() { 
			return tieuDe; 
		}
		public String getTacGia() {
			return tacGia; 
		}
		public int getNamXuatBan() { 
			return namXuatBan; 
		}
		public int getSoLuong() { 
			return soLuong; 
		}
		public double getGiaCoBan() { 
			return giaCoBan; 
		}
		public void setMaSach(String maSach) { 
			this.maSach = maSach; 
		}
		public void setTieude(String tieuDe) { 
			this.tieuDe = tieuDe; 
		}
		public void setTacGia(String tacGia) { 
			this.tacGia = tacGia; 
		}
		public void setNamXuatBan(int namXuatBan) { 
			this.namXuatBan = namXuatBan; 
		}
		public void setSoLuong(int soLuong) { 
			this.soLuong = soLuong; 
		}
		public void setGiaCoBan(double giaCoBan) { 
			this.giaCoBan = giaCoBan; 
		}

		public abstract double tinhGiaBan();

		@Override
		public String toString() {
        return  "Ma sach:" + this.maSach + "\n" +
                "Tieu de:" + this.tieuDe + "\n" +
                "Tac gia:" + this.tacGia + "\n" +
				"Nam xuat ban:" + this.namXuatBan + "\n" +
                "So luong:" + this.soLuong + "\n" +
				"Gia co ban:" + String.format("%,.0f", giaCoBan) + " VND"; 
    	}	
}
