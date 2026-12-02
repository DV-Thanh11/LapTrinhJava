# Dự án Java: Quản lý Thợ xây (Bài thực hành TH1)

Dự án minh họa các nguyên lý cốt lõi của Lập trình Hướng đối tượng (OOP) trong Java thông qua bài toán **Quản lý Thợ xây** tại công trình:
- **Đóng gói (Encapsulation):** Sử dụng `private` / `protected` kết hợp `getter`/`setter` có kiểm tra dữ liệu hợp lệ.
- **Kế thừa (Inheritance):** Lớp cha `ThoXay` và hai lớp con `ThoChinh`, `PhuHo`.
- **Ghi đè & Đa hình (Override & Polymorphism):** Ghi đè `layChucVu()`, `tinhLuong()`, `hienThiThongTin()` và xử lý thống nhất qua mảng kiểu lớp cha `ThoXay[]`.

---

## Cấu trúc thư mục

```text
LTjava/
├── docs/
│   ├── so_do_lop.md       # Sơ đồ lớp UML (Mermaid) và giải thích thiết kế chi tiết
│   └── so_do_lop.svg      # Ảnh sơ đồ lớp UML dạng vector (mở trực tiếp trên trình duyệt)
├── src/
│   ├── ThoXay.java        # Lớp cha ThoXay
│   ├── ThoChinh.java      # Lớp con ThoChinh (kế thừa ThoXay)
│   ├── PhuHo.java         # Lớp con PhuHo (kế thừa ThoXay)
│   └── Main.java          # Chương trình chính chạy thử nghiệm TH1
├── .gitignore             # Cấu hình bỏ qua file biên dịch & IDE cho dự án Java
└── README.md              # Tài liệu hướng dẫn sử dụng và phát triển dự án
```

---

## Sơ đồ lớp UML

Xem chi tiết sơ đồ lớp (Mermaid + giải thích thuộc tính, phương thức, kế thừa, ghi đè) tại:
- [docs/so_do_lop.md](docs/so_do_lop.md)
- [docs/so_do_lop.svg](docs/so_do_lop.svg)

---

## Hướng dẫn biên dịch và chạy chương trình

Mở terminal (PowerShell / CMD / Git Bash) tại thư mục gốc của dự án (`LTjava/`):

### Biên dịch mã nguồn vào thư mục `bin/`
```powershell
javac -encoding UTF-8 --release 8 -d bin src/*.java
```
*(Lưu ý: Tuỳ chọn `--release 8` giúp file `.class` tương thích tốt ngay cả khi máy chạy bằng JRE 8; nếu dùng hoàn toàn JDK 11+ bạn có thể bỏ `--release 8`.)*

### Chạy chương trình
Trên Windows PowerShell, bật UTF-8 cho console để hiển thị tiếng Việt có dấu chuẩn xác:
```powershell
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
java -cp bin Main
```

---

## Định hướng phát triển sang bài thực hành TH2

Dự án được tách lớp độc lập và cấu trúc thư mục rõ ràng để dễ dàng nâng cấp ở **TH2**:
1. Thêm lớp quản lý danh sách (`QuanLyThoXay`) sử dụng `ArrayList<ThoXay>` với chức năng thêm, sửa, xóa, tìm kiếm, sắp xếp theo lương.
2. Áp dụng `abstract class` hoặc `interface` (ví dụ `ITinhLuong`, `IXuatThongTin`) và xử lý ngoại lệ (`Exception`).
3. Bổ sung lưu/đọc dữ liệu từ file văn bản (`.txt` / `.csv`) và xây dựng menu tương tác dòng lệnh (`Scanner`).
