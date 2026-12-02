/**
 * Lớp con PhuHo (Phụ hồ) kế thừa từ lớp cha {@link ThoXay}.
 * <p>
 * Phụ hồ đảm nhận các công việc hỗ trợ thi công (trộn vữa, vận chuyển vật liệu...),
 * thu nhập gồm lương ngày công cơ bản cộng thêm tiền tăng ca theo giờ và hỗ trợ ăn ca.
 * </p>
 */
public class PhuHo extends ThoXay {
    // Các thuộc tính riêng của phụ hồ (private để đảm bảo tính đóng gói)
    private int soGioTangCa;
    private double donGiaTangCa;
    private double hoTroAnCa;

    /**
     * Constructor mặc định không tham số.
     */
    public PhuHo() {
        super();
        this.soGioTangCa = 0;
        this.donGiaTangCa = 0.0;
        this.hoTroAnCa = 0.0;
    }

    /**
     * Constructor đầy đủ tham số cho đối tượng PhuHo.
     *
     * @param maTho          Mã định danh của phụ hồ
     * @param hoTen          Họ và tên phụ hồ
     * @param namSinh        Năm sinh
     * @param soNgayCong     Số ngày công trong tháng
     * @param luongCoBanNgay Lương cơ bản mỗi ngày công (VNĐ)
     * @param soGioTangCa    Tổng số giờ tăng ca trong tháng (>= 0)
     * @param donGiaTangCa   Đơn giá mỗi giờ tăng ca (VNĐ, >= 0)
     * @param hoTroAnCa      Khoản hỗ trợ tiền ăn ca trong tháng (VNĐ, >= 0)
     */
    public PhuHo(String maTho, String hoTen, int namSinh, int soNgayCong, double luongCoBanNgay,
                 int soGioTangCa, double donGiaTangCa, double hoTroAnCa) {
        super(maTho, hoTen, namSinh, soNgayCong, luongCoBanNgay);
        setSoGioTangCa(soGioTangCa);
        setDonGiaTangCa(donGiaTangCa);
        setHoTroAnCa(hoTroAnCa);
    }

    // ==================== Getter & Setter ====================

    public int getSoGioTangCa() {
        return soGioTangCa;
    }

    public void setSoGioTangCa(int soGioTangCa) {
        if (soGioTangCa >= 0) {
            this.soGioTangCa = soGioTangCa;
        }
    }

    public double getDonGiaTangCa() {
        return donGiaTangCa;
    }

    public void setDonGiaTangCa(double donGiaTangCa) {
        if (donGiaTangCa >= 0) {
            this.donGiaTangCa = donGiaTangCa;
        }
    }

    public double getHoTroAnCa() {
        return hoTroAnCa;
    }

    public void setHoTroAnCa(double hoTroAnCa) {
        if (hoTroAnCa >= 0) {
            this.hoTroAnCa = hoTroAnCa;
        }
    }

    // ==================== Ghi đè (Override) ====================

    /**
     * Ghi đè phương thức lấy chức vụ từ lớp cha.
     *
     * @return Chuỗi "Phụ hồ"
     */
    @Override
    public String layChucVu() {
        return "Phụ hồ";
    }

    /**
     * Ghi đè phương thức tính lương cho phụ hồ:
     * {@code (soNgayCong * luongCoBanNgay) + (soGioTangCa * donGiaTangCa) + hoTroAnCa}.
     *
     * @return Tổng lương thực nhận của phụ hồ (VNĐ)
     */
    @Override
    public double tinhLuong() {
        return (getSoNgayCong() * luongCoBanNgay) + (soGioTangCa * donGiaTangCa) + hoTroAnCa;
    }

    /**
     * Ghi đè phương thức hiển thị thông tin, tái sử dụng phần hiển thị chung
     * từ lớp cha và bổ sung thông tin tăng ca, hỗ trợ ăn ca của phụ hồ.
     */
    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf("Số giờ tăng ca  : %d giờ%n", soGioTangCa);
        System.out.printf("Đơn giá tăng ca : %,.0f VNĐ/giờ%n", donGiaTangCa);
        System.out.printf("Hỗ trợ ăn ca    : %,.0f VNĐ%n", hoTroAnCa);
    }
}
