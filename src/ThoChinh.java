public class ThoChinh extends ThoXay {
    private int bacTho;
    private double heSoTayNghe;
    private double phuCapTrachNhiem;

    public ThoChinh() {
        super();
        this.bacTho = 1;
        this.heSoTayNghe = 1.0;
        this.phuCapTrachNhiem = 0.0;
    }

    public ThoChinh(String maTho, String hoTen, int namSinh, int soNgayCong, double luongCoBanNgay,
                    int bacTho, double heSoTayNghe, double phuCapTrachNhiem) {
        super(maTho, hoTen, namSinh, soNgayCong, luongCoBanNgay);
        setBacTho(bacTho);
        setHeSoTayNghe(heSoTayNghe);
        setPhuCapTrachNhiem(phuCapTrachNhiem);
    }

    public int getBacTho() { return bacTho; }
    public final void setBacTho(int bacTho) {
        if (bacTho < 1 || bacTho > 7) {
            throw new IllegalArgumentException("Bậc thợ phải nằm trong khoảng 1 - 7.");
        }
        this.bacTho = bacTho;
    }

    public double getHeSoTayNghe() { return heSoTayNghe; }
    public final void setHeSoTayNghe(double heSoTayNghe) {
        if (heSoTayNghe < 1.0) {
            throw new IllegalArgumentException("Hệ số tay nghề phải >= 1.0.");
        }
        this.heSoTayNghe = heSoTayNghe;
    }

    public double getPhuCapTrachNhiem() { return phuCapTrachNhiem; }
    public final void setPhuCapTrachNhiem(double phuCapTrachNhiem) {
        if (phuCapTrachNhiem < 0) {
            throw new IllegalArgumentException("Phụ cấp trách nhiệm không được âm.");
        }
        this.phuCapTrachNhiem = phuCapTrachNhiem;
    }

    @Override
    public String layChucVu() { return "Thợ chính"; }

    @Override
    public double tinhLuong() {
        return (getSoNgayCong() * luongCoBanNgay * heSoTayNghe) + phuCapTrachNhiem;
    }

    @Override
    public void lamViec() {
        System.out.println(getHoTen() + " (" + getMaTho() + " - Bậc " + bacTho + ") đang đọc bản vẽ và xây tô kết cấu chính.");
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Bậc thợ: " + bacTho + " | Hệ số tay nghề: " + heSoTayNghe
                + " | Phụ cấp TN: " + String.format("%,.0f", phuCapTrachNhiem) + " VNĐ");
    }
}
