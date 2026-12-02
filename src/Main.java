import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException ignored) {
        }

        List<ThoXay> ds = new ArrayList<>();

        try {
            ds.add(new ThoChinh("TC01", "Trần Minh Tâm", 1985, 26, 500000, 5, 1.35, 1500000));

            ThoChinh tc2 = new ThoChinh();
            tc2.setMaTho("TC02");
            tc2.setHoTen("Lê Hoàng Nam");
            tc2.setNamSinh(1988);
            tc2.setSoNgayCong(22);
            tc2.setLuongCoBanNgay(480000);
            tc2.setBacTho(4);
            tc2.setHeSoTayNghe(1.25);
            tc2.setPhuCapTrachNhiem(1000000);
            ds.add(tc2);

            ds.add(new PhuHo("PH01", "Phạm Quốc Bảo", 1998, 25, 320000, 18, 45000, 600000));
        } catch (IllegalArgumentException e) {
            System.out.println("[Lỗi dữ liệu] " + e.getMessage());
        } finally {
            System.out.println("Hoàn tất khởi tạo danh sách thợ xây.");
        }

        try {
            ThoChinh thoLoi1 = new ThoChinh("", "Nguyễn Văn A", 1990, 20, 450000, 3, 1.2, 500000);
            thoLoi1.hienThiThongTin();
        } catch (IllegalArgumentException e) {
            System.out.println("[Lỗi dữ liệu] " + e.getMessage());
        } finally {
            System.out.println("Hoàn tất kiểm tra mã thợ rỗng.");
        }

        try {
            ThoChinh thoLoi2 = new ThoChinh("TC03", "Đỗ Văn Bình", 1989, 24, 500000, 9, 1.3, 800000);
            thoLoi2.hienThiThongTin();
        } catch (IllegalArgumentException e) {
            System.out.println("[Lỗi dữ liệu] " + e.getMessage());
        } finally {
            System.out.println("Hoàn tất kiểm tra bậc thợ.");
        }

        try {
            PhuHo phuHoLoi = new PhuHo("PH02", "Hoàng Văn Dũng", 2012, 20, 300000, 10, 40000, 500000);
            phuHoLoi.hienThiThongTin();
        } catch (IllegalArgumentException e) {
            System.out.println("[Lỗi dữ liệu] " + e.getMessage());
        } finally {
            System.out.println("Hoàn tất kiểm tra năm sinh.");
        }

        try {
            PhuHo phuHoTest = new PhuHo("PH03", "Vũ Minh Tuấn", 1996, 20, 310000, 5, 40000, 400000);
            phuHoTest.setSoNgayCong(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("[Lỗi dữ liệu] " + e.getMessage());
        } finally {
            System.out.println("Hoàn tất kiểm tra ngày công.");
        }

        try {
            PhuHo phuHoTest2 = new PhuHo("PH04", "Ngô Thanh Hải", 1995, 22, 310000, 8, 40000, 400000);
            phuHoTest2.setSoGioTangCa(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("[Lỗi dữ liệu] " + e.getMessage());
        } finally {
            System.out.println("Hoàn tất kiểm tra giờ tăng ca.");
        }

        System.out.println();
        double tongQuyLuong = 0;
        for (ThoXay tho : ds) {
            tho.hienThiThongTin();
            tho.lamViec();
            tongQuyLuong += tho.tinhLuong();
            System.out.println();
        }

        System.out.println("Tổng số nhân sự: " + ds.size()
                + " | Tổng quỹ lương: " + String.format("%,.0f", tongQuyLuong) + " VNĐ");
    }
}
