/**
 * Lớp cha ThoXay (Thợ xây) mô tả thông tin chung và hành vi cơ bản
 * của một người thợ làm việc tại công trình xây dựng.
 * <p>
 * Đây là lớp nền tảng cho bài thực hành TH1 và có thể tiếp tục mở rộng
 * (ví dụ: chuyển sang abstract/interface, quản lý danh sách, đọc/ghi file) ở TH2.
 * </p>
 */
public class ThoXay {
    // Các thuộc tính đóng gói (Encapsulation) với mức truy cập private
    private String maTho;
    private String hoTen;
    private int namSinh;
    private int soNgayCong;

    // Mức lương cơ bản theo ngày dùng protected để các lớp con có thể truy cập trực tiếp khi tính lương
    protected double luongCoBanNgay;

    /**
     * Constructor mặc định không tham số.
     */
    public ThoXay() {
        this.maTho = "";
        this.hoTen = "Chưa cập nhật";
        this.namSinh = 1990;
        this.soNgayCong = 0;
        this.luongCoBanNgay = 0.0;
    }

    /**
     * Constructor đầy đủ tham số để khởi tạo đối tượng ThoXay.
     *
     * @param maTho          Mã định danh của thợ xây
     * @param hoTen          Họ và tên thợ xây
     * @param namSinh        Năm sinh
     * @param soNgayCong     Số ngày công thực tế trong tháng (>= 0)
     * @param luongCoBanNgay Mức lương cơ bản mỗi ngày công (VNĐ, >= 0)
     */
    public ThoXay(String maTho, String hoTen, int namSinh, int soNgayCong, double luongCoBanNgay) {
        setMaTho(maTho);
        setHoTen(hoTen);
        setNamSinh(namSinh);
        setSoNgayCong(soNgayCong);
        setLuongCoBanNgay(luongCoBanNgay);
    }

    // ==================== Getter & Setter ====================

    public String getMaTho() {
        return maTho;
    }

    public void setMaTho(String maTho) {
        this.maTho = (maTho != null) ? maTho.trim() : "";
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        if (hoTen != null && !hoTen.trim().isEmpty()) {
            this.hoTen = hoTen.trim();
        }
    }

    public int getNamSinh() {
        return namSinh;
    }

    public void setNamSinh(int namSinh) {
        if (namSinh >= 1940 && namSinh <= 2015) {
            this.namSinh = namSinh;
        }
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0) {
            this.soNgayCong = soNgayCong;
        }
    }

    public double getLuongCoBanNgay() {
        return luongCoBanNgay;
    }

    public void setLuongCoBanNgay(double luongCoBanNgay) {
        if (luongCoBanNgay >= 0) {
            this.luongCoBanNgay = luongCoBanNgay;
        }
    }

    // ==================== Nghiệp vụ & Hiển thị ====================

    /**
     * Trả về tên chức vụ/vị trí công việc.
     * Lớp con sẽ ghi đè (override) phương thức này.
     *
     * @return Chuỗi mô tả chức vụ
     */
    public String layChucVu() {
        return "Thợ xây";
    }

    /**
     * Tính lương tháng của thợ xây theo công thức cơ bản:
     * {@code soNgayCong * luongCoBanNgay}.
     * Các lớp con sẽ ghi đè (override) để áp dụng công thức tính lương riêng.
     *
     * @return Tổng tiền lương (VNĐ)
     */
    public double tinhLuong() {
        return soNgayCong * luongCoBanNgay;
    }

    /**
     * Hiển thị thông tin chi tiết của thợ xây ra màn hình console.
     * Lớp con có thể ghi đè và gọi {@code super.hienThiThongTin()} để mở rộng thông tin.
     */
    public void hienThiThongTin() {
        System.out.println("--------------------------------------------------");
        System.out.printf("Mã thợ          : %s%n", maTho);
        System.out.printf("Họ và tên       : %s%n", hoTen);
        System.out.printf("Chức vụ         : %s%n", layChucVu());
        System.out.printf("Năm sinh        : %d%n", namSinh);
        System.out.printf("Số ngày công    : %d ngày%n", soNgayCong);
        System.out.printf("Lương cơ bản    : %,.0f VNĐ/ngày%n", luongCoBanNgay);
        System.out.printf("Tổng lương tháng: %,.0f VNĐ%n", tinhLuong());
    }

    @Override
    public String toString() {
        return String.format("%s [%s - %s] | Ngày công: %d | Lương: %,.0f VNĐ",
                layChucVu(), maTho, hoTen, soNgayCong, tinhLuong());
    }
}
