import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

public class Main {
    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException ignored) {
        }

        System.out.println("==================================================");
        System.out.println("   CHƯƠNG TRÌNH QUẢN LÝ THỢ XÂY - BÀI TH2");
        System.out.println("==================================================");

        // Phần 1: Kiểm thử dữ liệu hợp lệ và tính đa hình qua IAction / ThoXay
        try {
            ThoChinh thoChinh1 = new ThoChinh("TC01", "Trần Minh Tâm", 1985, 26, 500000, 5, 1.35, 1500000);

            ThoChinh thoChinh2 = new ThoChinh();
            thoChinh2.setMaTho("TC02");
            thoChinh2.setHoTen("Lê Hoàng Nam");
            thoChinh2.setNamSinh(1988);
            thoChinh2.setSoNgayCong(22);
            thoChinh2.setLuongCoBanNgay(480000);
            thoChinh2.setBacTho(4);
            thoChinh2.setHeSoTayNghe(1.25);
            thoChinh2.setPhuCapTrachNhiem(1000000);

            PhuHo phuHo1 = new PhuHo("PH01", "Phạm Quốc Bảo", 1998, 25, 320000, 18, 45000, 600000);

            IAction[] danhSachNhanSu = {thoChinh1, thoChinh2, phuHo1};
            double tongQuyLuong = 0;

            for (IAction nhanSu : danhSachNhanSu) {
                nhanSu.hienThiThongTin();
                nhanSu.lamViec();
                tongQuyLuong += nhanSu.tinhLuong();
            }

            System.out.println("==================================================");
            System.out.printf("Tổng số nhân sự : %d người%n", danhSachNhanSu.length);
            System.out.printf("Tổng quỹ lương  : %,.0f VNĐ%n", tongQuyLuong);
            System.out.println("==================================================");
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi dữ liệu không mong muốn: " + e.getMessage());
        } finally {
            System.out.println("-> Hoàn tất kiểm thử dữ liệu hợp lệ.");
        }

        // Phần 2: Kiểm thử bắt ngoại lệ khi cố tình truyền dữ liệu sai
        System.out.println("\n[KIỂM THỬ XỬ LÝ NGOẠI LỆ (EXCEPTION HANDLING)]");

        try {
            ThoChinh thoLoi1 = new ThoChinh("", "Nguyễn Văn A", 1990, 20, 450000, 3, 1.2, 500000);
            thoLoi1.hienThiThongTin();
        } catch (IllegalArgumentException e) {
            System.out.println("1. Bắt lỗi mã thợ rỗng: " + e.getMessage());
        } finally {
            System.out.println("   -> Hoàn tất kiểm tra tình huống 1.");
        }

        try {
            ThoChinh thoLoi2 = new ThoChinh("TC03", "Đỗ Văn Bình", 1989, 24, 500000, 9, 1.3, 800000);
            thoLoi2.hienThiThongTin();
        } catch (IllegalArgumentException e) {
            System.out.println("2. Bắt lỗi bậc thợ ngoài khoảng 1-7: " + e.getMessage());
        } finally {
            System.out.println("   -> Hoàn tất kiểm tra tình huống 2.");
        }

        try {
            PhuHo phuHoLoi = new PhuHo("PH02", "Hoàng Văn Dũng", 2012, 20, 300000, 10, 40000, 500000);
            phuHoLoi.hienThiThongTin();
        } catch (IllegalArgumentException e) {
            System.out.println("3. Bắt lỗi năm sinh không hợp lệ: " + e.getMessage());
        } finally {
            System.out.println("   -> Hoàn tất kiểm tra tình huống 3.");
        }

        try {
            PhuHo phuHoTest = new PhuHo("PH03", "Vũ Minh Tuấn", 1996, 20, 310000, 5, 40000, 400000);
            phuHoTest.setSoNgayCong(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("4. Bắt lỗi số ngày công âm qua setter: " + e.getMessage());
        } finally {
            System.out.println("   -> Hoàn tất kiểm tra tình huống 4.");
        }

        try {
            PhuHo phuHoTest2 = new PhuHo("PH04", "Ngô Thanh Hải", 1995, 22, 310000, 8, 40000, 400000);
            phuHoTest2.setSoGioTangCa(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("5. Bắt lỗi giờ tăng ca âm qua setter: " + e.getMessage());
        } finally {
            System.out.println("   -> Hoàn tất kiểm tra tình huống 5.");
        }

        System.out.println("Chương trình kết thúc an toàn sau khi xử lý toàn bộ ngoại lệ.");
    }
}
