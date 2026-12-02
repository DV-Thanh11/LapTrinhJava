public abstract class ThoXay implements IAction {
    private String maTho;
    private String hoTen;
    private int namSinh;
    private int soNgayCong;
    protected double luongCoBanNgay;

    public ThoXay() {
        this.maTho = "TX000";
        this.hoTen = "Chưa cập nhật";
        this.namSinh = 1990;
        this.soNgayCong = 0;
        this.luongCoBanNgay = 0.0;
    }

    public ThoXay(String maTho, String hoTen, int namSinh, int soNgayCong, double luongCoBanNgay) {
        setMaTho(maTho);
        setHoTen(hoTen);
        setNamSinh(namSinh);
        setSoNgayCong(soNgayCong);
        setLuongCoBanNgay(luongCoBanNgay);
    }

    private String requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " không được để trống.");
        }
        return value.trim();
    }

    public String getMaTho() { return maTho; }
    public final void setMaTho(String maTho) {
        this.maTho = requireNonBlank(maTho, "Mã thợ");
    }

    public String getHoTen() { return hoTen; }
    public final void setHoTen(String hoTen) {
        this.hoTen = requireNonBlank(hoTen, "Họ tên");
    }

    public int getNamSinh() { return namSinh; }
    public final void setNamSinh(int namSinh) {
        if (namSinh < 1940 || namSinh > 2008) {
            throw new IllegalArgumentException("Năm sinh phải nằm trong khoảng 1940 - 2008.");
        }
        this.namSinh = namSinh;
    }

    public int getSoNgayCong() { return soNgayCong; }
    public final void setSoNgayCong(int soNgayCong) {
        if (soNgayCong < 0 || soNgayCong > 31) {
            throw new IllegalArgumentException("Số ngày công phải nằm trong khoảng 0 - 31.");
        }
        this.soNgayCong = soNgayCong;
    }

    public double getLuongCoBanNgay() { return luongCoBanNgay; }
    public final void setLuongCoBanNgay(double luongCoBanNgay) {
        if (luongCoBanNgay < 0) {
            throw new IllegalArgumentException("Lương cơ bản theo ngày không được âm.");
        }
        this.luongCoBanNgay = luongCoBanNgay;
    }

    public abstract String layChucVu();

    @Override
    public abstract double tinhLuong();

    @Override
    public abstract void lamViec();

    @Override
    public void hienThiThongTin() {
        System.out.println("Mã thợ: " + maTho + " | Họ tên: " + hoTen
                + " | Chức vụ: " + layChucVu() + " | Năm sinh: " + namSinh
                + " | Ngày công: " + soNgayCong
                + " | Lương CB: " + String.format("%,.0f", luongCoBanNgay) + " VNĐ"
                + " | Tổng lương: " + String.format("%,.0f", tinhLuong()) + " VNĐ");
    }

    @Override
    public String toString() {
        return layChucVu() + " [" + maTho + " - " + hoTen + "] | Lương: "
                + String.format("%,.0f", tinhLuong()) + " VNĐ";
    }
}
