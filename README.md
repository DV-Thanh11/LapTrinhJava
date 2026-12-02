# Dự án Java: Quản lý Thợ xây (TH1 & TH2)

Dự án minh họa đầy đủ các nguyên lý Lập trình Hướng đối tượng (OOP) trong Java thông qua bài toán **Quản lý Thợ xây** tại công trình, đã hoàn thiện nâng cấp lên **Bài thực hành TH2**:
- **Giao diện (Interface):** `IAction` định nghĩa các hành động chung (`tinhLuong()`, `hienThiThongTin()`, `lamViec()`).
- **Lớp trừu tượng (Abstract Class):** `ThoXay` triển khai `IAction`, giữ thuộc tính/phương thức chung và khai báo `abstract` cho các hành vi đặc thù (`layChucVu()`, `tinhLuong()`, `lamViec()`).
- **Kế thừa & Đa hình (Inheritance & Polymorphism):** Hai lớp con `ThoChinh` và `PhuHo` kế thừa `ThoXay`, cài đặt đầy đủ phương thức trừu tượng và ghi đè `hienThiThongTin()`.
- **Xử lý ngoại lệ (Exception Handling):** Kiểm tra đầu vào trong constructor/`final` setter và ném `IllegalArgumentException`; `Main` dùng đầy đủ khối `try - catch - finally` để kiểm thử cả dữ liệu hợp lệ và dữ liệu sai.

---

## Cấu trúc thư mục

```text
LTjava/
├── docs/
│   ├── ThoXay.drawio      # File sơ đồ lớp UML mở trực tiếp trên app.diagrams.net
│   ├── so_do_lop.md       # Sơ đồ lớp UML (Mermaid) và giải thích thiết kế TH2
│   └── so_do_lop.svg      # Ảnh sơ đồ lớp UML dạng vector (mở trực tiếp trên trình duyệt)
├── src/
│   ├── IAction.java       # Giao diện hành động chung
│   ├── ThoXay.java        # Lớp trừu tượng ThoXay (implements IAction)
│   ├── ThoChinh.java      # Lớp con ThoChinh (extends ThoXay)
│   ├── PhuHo.java         # Lớp con PhuHo (extends ThoXay)
│   └── Main.java          # Chương trình chạy thử TH2 & kiểm thử try-catch-finally
├── .gitignore             # Cấu hình bỏ qua file biên dịch & IDE cho dự án Java
└── README.md              # Tài liệu hướng dẫn sử dụng
```

---

## Sơ đồ lớp UML

Xem chi tiết sơ đồ lớp TH2 (`<<interface>>`, `<<abstract>>`, `implements`, `extends` và quan hệ phụ thuộc từ `Main`) tại:
- [docs/ThoXay.drawio](docs/ThoXay.drawio) (mở/chỉnh sửa trực tiếp trên [app.diagrams.net](https://app.diagrams.net/))
- [docs/so_do_lop.md](docs/so_do_lop.md)
- [docs/so_do_lop.svg](docs/so_do_lop.svg)

---

## Hướng dẫn biên dịch và chạy chương trình (TH2)

Mở terminal (PowerShell / CMD / Git Bash) tại thư mục gốc `LTjava/`:

### Biên dịch mã nguồn vào thư mục `bin/`
```powershell
javac -encoding UTF-8 --release 8 -d bin src/*.java
```

### Chạy chương trình
Trên Windows PowerShell, bật UTF-8 cho console để hiển thị tiếng Việt có dấu chuẩn xác:
```powershell
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
java -cp bin Main
```

### Kết quả kiểm thử trong `Main.java`
1. **Dữ liệu hợp lệ:** Khởi tạo `ThoChinh`, `PhuHo`, duyệt mảng đa hình `IAction[]`, hiển thị thông tin, mô phỏng công việc (`lamViec()`), tính tổng quỹ lương và kết thúc khối `finally`.
2. **Dữ liệu sai (Exception Handling):** Dùng `try - catch - finally` bắt và xử lý an toàn `IllegalArgumentException` cho 5 tình huống lỗi (mã thợ rỗng, bậc thợ ngoài khoảng 1–7, năm sinh không hợp lệ, số ngày công âm, giờ tăng ca âm).
