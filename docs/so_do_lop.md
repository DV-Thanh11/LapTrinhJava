# Sơ đồ lớp UML - Chủ đề Thợ xây (TH1)

Tài liệu này mô tả thiết kế hướng đối tượng cho hệ thống **Quản lý Thợ xây** phục vụ bài thực hành **TH1**, đảm bảo nền tảng chuẩn bị cho việc mở rộng sang **TH2**.

> [!TIP]
> Bạn có thể xem sơ đồ trực tiếp bằng Mermaid ngay dưới đây (hiển thị tự động trên GitHub/VS Code) hoặc mở file ảnh vector [so_do_lop.svg](so_do_lop.svg) bằng trình duyệt.

## 1. Sơ đồ lớp UML (Mermaid)

```mermaid
classDiagram
    class ThoXay {
        -String maTho
        -String hoTen
        -int namSinh
        -int soNgayCong
        #double luongCoBanNgay
        +ThoXay()
        +ThoXay(maTho, hoTen, namSinh, soNgayCong, luongCoBanNgay)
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
        +layChucVu() String
        +tinhLuong() double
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
        +hienThiThongTin() void «override»
    }

    ThoXay <|-- ThoChinh : kế thừa (extends)
    ThoXay <|-- PhuHo : kế thừa (extends)
```

---

## 2. Giải thích thiết kế hướng đối tượng

### Ký hiệu mức độ truy cập (Encapsulation)
- `-` (`private`): Thuộc tính chỉ truy cập trực tiếp bên trong chính lớp đó, bên ngoài giao tiếp thông qua các phương thức `getter` / `setter` có kiểm tra dữ liệu hợp lệ.
- `#` (`protected`): Thuộc tính `luongCoBanNgay` ở lớp cha `ThoXay` cho phép các lớp con (`ThoChinh`, `PhuHo`) truy cập trực tiếp trong công thức tính lương.
- `+` (`public`): Các constructor và phương thức nghiệp vụ công khai.

### Quan hệ kế thừa và Ghi đè (Inheritance & Override)
1. **Lớp cha `ThoXay`**:
   - Chứa các thuộc tính chung của mọi thợ xây: `maTho`, `hoTen`, `namSinh`, `soNgayCong`, `luongCoBanNgay`.
   - Công thức tính lương cơ bản:
     $$\text{Lương} = \text{soNgayCong} \times \text{luongCoBanNgay}$$
2. **Lớp con `ThoChinh` kế thừa `ThoXay`**:
   - Bổ sung thuộc tính đặc thù: `bacTho` (1–7), `heSoTayNghe`, `phuCapTrachNhiem`.
   - `@Override layChucVu()`: trả về `"Thợ chính"`.
   - `@Override tinhLuong()`:
     $$\text{Lương} = (\text{soNgayCong} \times \text{luongCoBanNgay} \times \text{heSoTayNghe}) + \text{phuCapTrachNhiem}$$
   - `@Override hienThiThongTin()`: gọi `super.hienThiThongTin()` và in thêm bậc thợ, hệ số tay nghề, phụ cấp trách nhiệm.
3. **Lớp con `PhuHo` kế thừa `ThoXay`**:
   - Bổ sung thuộc tính đặc thù: `soGioTangCa`, `donGiaTangCa`, `hoTroAnCa`.
   - `@Override layChucVu()`: trả về `"Phụ hồ"`.
   - `@Override tinhLuong()`:
     $$\text{Lương} = (\text{soNgayCong} \times \text{luongCoBanNgay}) + (\text{soGioTangCa} \times \text{donGiaTangCa}) + \text{hoTroAnCa}$$
   - `@Override hienThiThongTin()`: gọi `super.hienThiThongTin()` và in thêm thông tin tăng ca, hỗ trợ ăn ca.

---

## 3. Định hướng mở rộng cho bài thực hành TH2

Cấu trúc hiện tại sẵn sàng để phát triển tiếp ở **TH2**:
- Có thể thêm lớp quản lý danh sách (ví dụ `QuanLyThoXay` dùng `ArrayList<ThoXay>`) để nhập/xuất, tìm kiếm, sắp xếp theo lương hoặc theo mã thợ.
- Có thể chuyển `ThoXay` thành lớp trừu tượng (`abstract class`) hoặc bổ sung `interface` (ví dụ `ITinhLuong`, `IXuatBaoCao`).
- Có thể bổ sung lớp xử lý đọc/ghi file văn bản hoặc CSV/JSON và xử lý ngoại lệ (`try-catch`, custom exception).
