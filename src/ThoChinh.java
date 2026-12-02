/**
 * Lớp con ThoChinh (Thợ chính) kế thừa từ lớp cha {@link ThoXay}.
 * <p>
 * Thợ chính có trình độ chuyên môn và tay nghề cao (thể hiện qua bậc thợ,
 * hệ số tay nghề) và được hưởng thêm phụ cấp trách nhiệm tổ đội.
 * </p>
 */
public class ThoChinh extends ThoXay {
    // Các thuộc tính riêng của thợ chính (private để đảm bảo tính đóng gói)
    private int bacTho;
    private double heSoTayNghe;
    private double phuCapTrachNhiem;

    /**
     * Constructor mặc định không tham số.
     */
    public ThoChinh() {
        super();
        this.bacTho = 1;
        this.heSoTayNghe = 1.0;
        this.phuCapTrachNhiem = 0.0;
    }

    /**
     * Constructor đầy đủ tham số cho đối tượng ThoChinh.
     *
     * @param maTho            Mã định danh của thợ chính
     * @param hoTen            Họ và tên thợ chính
     * @param namSinh          Năm sinh
     * @param soNgayCong       Số ngày công trong tháng
     * @param luongCoBanNgay   Lương cơ bản mỗi ngày công (VNĐ)
     * @param bacTho           Bậc tay nghề (từ 1 đến 7)
     * @param heSoTayNghe      Hệ số nhân theo tay nghề (>= 1.0)
     * @param phuCapTrachNhiem Phụ cấp trách nhiệm hàng tháng (VNĐ, >= 0)
     */
    public ThoChinh(String maTho, String hoTen, int namSinh, int soNgayCong, double luongCoBanNgay,
                    int bacTho, double heSoTayNghe, double phuCapTrachNhiem) {
        super(maTho, hoTen, namSinh, soNgayCong, luongCoBanNgay);
        setBacTho(bacTho);
        setHeSoTayNghe(heSoTayNghe);
        setPhuCapTrachNhiem(phuCapTrachNhiem);
    }

    // ==================== Getter & Setter ====================

    public int getBacTho() {
        return bacTho;
    }

    public void setBacTho(int bacTho) {
        if (bacTho >= 1 && bacTho <= 7) {
            this.bacTho = bacTho;
        }
    }

    public double getHeSoTayNghe() {
        return heSoTayNghe;
    }

    public void setHeSoTayNghe(double heSoTayNghe) {
        if (heSoTayNghe >= 1.0) {
            this.heSoTayNghe = heSoTayNghe;
        }
    }

    public double getPhuCapTrachNhiem() {
        return phuCapTrachNhiem;
    }

    public void setPhuCapTrachNhiem(double phuCapTrachNhiem) {
        if (phuCapTrachNhiem >= 0) {
            this.phuCapTrachNhiem = phuCapTrachNhiem;
        }
    }

    // ==================== Ghi đè (Override) ====================

    /**
     * Ghi đè phương thức lấy chức vụ từ lớp cha.
     *
     * @return Chuỗi "Thợ chính"
     */
    @Override
    public String layChucVu() {
        return "Thợ chính";
    }

    /**
     * Ghi đè phương thức tính lương cho thợ chính:
     * {@code (soNgayCong * luongCoBanNgay * heSoTayNghe) + phuCapTrachNhiem}.
     *
     * @return Tổng lương thực nhận của thợ chính (VNĐ)
     */
    @Override
    public double tinhLuong() {
        return (getSoNgayCong() * luongCoBanNgay * heSoTayNghe) + phuCapTrachNhiem;
    }

    /**
     * Ghi đè phương thức hiển thị thông tin, tái sử dụng phần hiển thị chung
     * từ lớp cha và bổ sung các thông tin đặc thù của thợ chính.
     */
    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf("Bậc thợ         : Bậc %d%n", bacTho);
        System.out.printf("Hệ số tay nghề  : %.2f%n", heSoTayNghe);
        System.out.printf("Phụ cấp TN      : %,.0f VNĐ%n", phuCapTrachNhiem);
    }
}
