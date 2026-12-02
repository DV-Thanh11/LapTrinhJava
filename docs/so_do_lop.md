# Sơ đồ lớp UML - Chủ đề Thợ xây (TH2)

Tài liệu này mô tả thiết kế hướng đối tượng nâng cấp cho bài thực hành **TH2**, áp dụng đầy đủ **Interface (`IAction`)**, **Abstract Class (`ThoXay`)**, **Kế thừa & Đa hình (`ThoChinh`, `PhuHo`)**, **Xử lý ngoại lệ (`IllegalArgumentException`)** và lớp kiểm thử **`Main`** (`try - catch - finally`).

> [!TIP]
> Bạn có thể xem sơ đồ trực tiếp bằng Mermaid ngay dưới đây (hiển thị tự động trên GitHub/VS Code) hoặc mở file ảnh vector [so_do_lop.svg](so_do_lop.svg) bằng trình duyệt.

## 1. Sơ đồ lớp UML (Mermaid)

```mermaid
classDiagram
    class IAction {
        <<interface>>
        +tinhLuong() double
        +hienThiThongTin() void
        +lamViec() void
    }

    class ThoXay {
        <<abstract>>
        -String maTho
        -String hoTen
        -int namSinh
        -int soNgayCong
        #double luongCoBanNgay
        +ThoXay()
        +ThoXay(maTho, hoTen, namSinh, soNgayCong, luongCoBanNgay)
        -requireNonBlank(String value, String fieldName) String
        +getMaTho() String
        +setMaTho(String maTho) void
        +getHoTen() String
        +setHoTen(String hoTen) void
        +getNamSinh() int
        +setNamSinh(int namSinh) void
        +getSoNgayCong() int
        +setSoNgayCong(int soNgayCong) void
        +getLuongCoBanNgay() double
        +setLuongCoBanNgay(double luongCoBanNgay) void
        +layChucVu()* String
        +tinhLuong()* double
        +lamViec()* void
        +hienThiThongTin() void
        +toString() String
    }

    class ThoChinh {
        -int bacTho
        -double heSoTayNghe
        -double phuCapTrachNhiem
        +ThoChinh()
        +ThoChinh(maTho, hoTen, namSinh, soNgayCong, luongCoBanNgay, bacTho, heSoTayNghe, phuCapTrachNhiem)
        +getBacTho() int
        +setBacTho(int bacTho) void
        +getHeSoTayNghe() double
        +setHeSoTayNghe(double heSoTayNghe) void
        +getPhuCapTrachNhiem() double
        +setPhuCapTrachNhiem(double phuCapTrachNhiem) void
        +layChucVu() String «override»
        +tinhLuong() double «override»
        +lamViec() void «override»
        +hienThiThongTin() void «override»
    }

    class PhuHo {
        -int soGioTangCa
        -double donGiaTangCa
        -double hoTroAnCa
        +PhuHo()
        +PhuHo(maTho, hoTen, namSinh, soNgayCong, luongCoBanNgay, soGioTangCa, donGiaTangCa, hoTroAnCa)
        +getSoGioTangCa() int
        +setSoGioTangCa(int soGioTangCa) void
        +getDonGiaTangCa() double
        +setDonGiaTangCa(double donGiaTangCa) void
        +getHoTroAnCa() double
        +setHoTroAnCa(double hoTroAnCa) void
        +layChucVu() String «override»
        +tinhLuong() double «override»
        +lamViec() void «override»
        +hienThiThongTin() void «override»
    }

    class Main {
        +main(String[] args) void
    }

    IAction <|.. ThoXay : implements
    ThoXay <|-- ThoChinh : extends
    ThoXay <|-- PhuHo : extends
    Main ..> ThoXay : phụ thuộc
    Main ..> ThoChinh : phụ thuộc
    Main ..> PhuHo : phụ thuộc
```

---

## 2. Các nâng cấp chính ở TH2

### A. Giao diện `IAction` (`<<interface>>`)
- Chuẩn hóa bộ hành động chung cho mọi nhân sự thợ xây:
  - `tinhLuong()`
  - `hienThiThongTin()`
  - `lamViec()`
- Cho phép lớp `Main` quản lý đồng nhất các đối tượng thông qua kiểu giao diện `IAction[]`.

### B. Lớp trừu tượng `ThoXay` (`<<abstract>>`)
- Khai báo `public abstract class ThoXay implements IAction`, không cho phép khởi tạo trực tiếp `new ThoXay(...)`.
- Giữ lại các thuộc tính dùng chung (`maTho`, `hoTen`, `namSinh`, `soNgayCong`, `luongCoBanNgay`), bộ `getter`/`setter` (`final` cho các setter gọi trong constructor), `hienThiThongTin()` và `toString()`.
- Định nghĩa các phương thức `abstract`: `layChucVu()`, `tinhLuong()`, `lamViec()` để bắt buộc `ThoChinh` và `PhuHo` phải cài đặt cụ thể.

### C. Xử lý ngoại lệ (`IllegalArgumentException`) & Lớp `Main`
Tất cả constructor (qua setter) và các phương thức `setter` đều kiểm tra tính hợp lệ và ném `IllegalArgumentException` nếu vi phạm:
- `ThoXay`:
  - `maTho`, `hoTen` rỗng hoặc chỉ chứa khoảng trắng.
  - `namSinh` ngoài khoảng `1940 - 2008`.
  - `soNgayCong` ngoài khoảng `0 - 31`.
  - `luongCoBanNgay < 0`.
- `ThoChinh`:
  - `bacTho` ngoài khoảng `1 - 7`.
  - `heSoTayNghe < 1.0`.
  - `phuCapTrachNhiem < 0`.
- `PhuHo`:
  - `soGioTangCa < 0`, `donGiaTangCa < 0`, `hoTroAnCa < 0`.
- `Main`:
  - Phụ thuộc vào `ThoXay` (cùng `IAction`), `ThoChinh` và `PhuHo` để chạy thử nghiệm đa hình và bắt lỗi an toàn bằng khối `try { ... } catch { ... } finally { ... }`.
