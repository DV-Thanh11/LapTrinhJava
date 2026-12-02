import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

/**
 * Lớp Main dùng để chạy thử nghiệm chương trình quản lý Thợ xây (Bài thực hành TH1).
 * <p>
 * Chương trình kiểm tra:
 * 1. Khởi tạo đối tượng bằng constructor đầy đủ và constructor mặc định + setter.
 * 2. Tính đóng gói (getter/setter có kiểm tra hợp lệ).
 * 3. Tính kế thừa và ghi đè (override) phương thức {@code tinhLuong()}, {@code hienThiThongTin()}.
 * 4. Tính đa hình (polymorphism) thông qua mảng kiểu lớp cha {@link ThoXay}.
 * </p>
 */
public class Main {
    public static void main(String[] args) {
        // Thiết lập xuất tiếng Việt UTF-8 ổn định trên console Windows
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            // Giữ nguyên luồng xuất mặc định nếu không hỗ trợ UTF-8
        }

        System.out.println("==================================================");
        System.out.println("   CHƯƠNG TRÌNH QUẢN LÝ THỢ XÂY - BÀI TH1");
        System.out.println("==================================================");

        // 1. Tạo đối tượng lớp cha ThoXay bằng constructor đầy đủ
        ThoXay thoCoBan = new ThoXay(
                "TX01",
                "Nguyễn Văn An",
                1992,
                24,
                400000
        );

        // 2. Tạo đối tượng lớp con ThoChinh bằng constructor đầy đủ
        ThoChinh thoChinh1 = new ThoChinh(
                "TC01",
                "Trần Minh Tâm",
                1985,
                26,
                500000,
                5,
                1.35,
                1500000
        );

        // 3. Tạo đối tượng ThoChinh bằng constructor mặc định và cập nhật qua Setter
        ThoChinh thoChinh2 = new ThoChinh();
        thoChinh2.setMaTho("TC02");
        thoChinh2.setHoTen("Lê Hoàng Nam");
        thoChinh2.setNamSinh(1988);
        thoChinh2.setSoNgayCong(22);
        thoChinh2.setLuongCoBanNgay(480000);
        thoChinh2.setBacTho(4);
        thoChinh2.setHeSoTayNghe(1.25);
        thoChinh2.setPhuCapTrachNhiem(1000000);

        // 4. Tạo đối tượng lớp con PhuHo bằng constructor đầy đủ
        PhuHo phuHo1 = new PhuHo(
                "PH01",
                "Phạm Quốc Bảo",
                1998,
                25,
                320000,
                18,
                45000,
                600000
        );

        // Kiểm tra tính đa hình: lưu tất cả đối tượng vào mảng kiểu lớp cha ThoXay
        ThoXay[] danhSachTho = {thoCoBan, thoChinh1, thoChinh2, phuHo1};

        double tongQuyLuong = 0;
        for (ThoXay tho : danhSachTho) {
            tho.hienThiThongTin();
            tongQuyLuong += tho.tinhLuong();
        }

        System.out.println("==================================================");
        System.out.printf("Tổng số nhân sự : %d người%n", danhSachTho.length);
        System.out.printf("Tổng quỹ lương  : %,.0f VNĐ%n", tongQuyLuong);
        System.out.println("==================================================");

        // Kiểm tra cập nhật thông tin qua Getter/Setter
        System.out.println("\n[Kiểm tra cập nhật số ngày công qua Setter cho PH01]");
        System.out.printf("Lương cũ của %s (%s): %,.0f VNĐ%n",
                phuHo1.getHoTen(), phuHo1.layChucVu(), phuHo1.tinhLuong());

        phuHo1.setSoNgayCong(28);
        phuHo1.setSoGioTangCa(24);
        System.out.printf("Lương mới sau khi tăng ngày công (%d ngày, %d giờ tăng ca): %,.0f VNĐ%n",
                phuHo1.getSoNgayCong(), phuHo1.getSoGioTangCa(), phuHo1.tinhLuong());
    }
}
