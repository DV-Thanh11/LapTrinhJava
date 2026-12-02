public class PhuHo extends ThoXay {
    private int soGioTangCa;
    private double donGiaTangCa;
    private double hoTroAnCa;

    public PhuHo() {
        super();
        this.soGioTangCa = 0;
        this.donGiaTangCa = 0.0;
        this.hoTroAnCa = 0.0;
    }

    public PhuHo(String maTho, String hoTen, int namSinh, int soNgayCong, double luongCoBanNgay,
                 int soGioTangCa, double donGiaTangCa, double hoTroAnCa) {
        super(maTho, hoTen, namSinh, soNgayCong, luongCoBanNgay);
        setSoGioTangCa(soGioTangCa);
        setDonGiaTangCa(donGiaTangCa);
        setHoTroAnCa(hoTroAnCa);
    }

    public int getSoGioTangCa() {
        return soGioTangCa;
    }

    public final void setSoGioTangCa(int soGioTangCa) {
        if (soGioTangCa < 0) {
            throw new IllegalArgumentException("Số giờ tăng ca không được âm.");
        }
        this.soGioTangCa = soGioTangCa;
    }

    public double getDonGiaTangCa() {
        return donGiaTangCa;
    }

    public final void setDonGiaTangCa(double donGiaTangCa) {
        if (donGiaTangCa < 0) {
            throw new IllegalArgumentException("Đơn giá tăng ca không được âm.");
        }
        this.donGiaTangCa = donGiaTangCa;
    }

    public double getHoTroAnCa() {
        return hoTroAnCa;
    }

    public final void setHoTroAnCa(double hoTroAnCa) {
        if (hoTroAnCa < 0) {
            throw new IllegalArgumentException("Hỗ trợ ăn ca không được âm.");
        }
        this.hoTroAnCa = hoTroAnCa;
    }

    @Override
    public String layChucVu() {
        return "Phụ hồ";
    }

    @Override
    public double tinhLuong() {
        // Lương phụ hồ gồm ngày công cơ bản, tiền tăng ca theo giờ và hỗ trợ ăn ca
        return (getSoNgayCong() * luongCoBanNgay) + (soGioTangCa * donGiaTangCa) + hoTroAnCa;
    }

    @Override
    public void lamViec() {
        System.out.printf("%s (%s) đang trộn vữa và vận chuyển gạch phục vụ tổ thi công.%n",
                getHoTen(), getMaTho());
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf("Số giờ tăng ca  : %d giờ%n", soGioTangCa);
        System.out.printf("Đơn giá tăng ca : %,.0f VNĐ/giờ%n", donGiaTangCa);
        System.out.printf("Hỗ trợ ăn ca    : %,.0f VNĐ%n", hoTroAnCa);
    }
}
