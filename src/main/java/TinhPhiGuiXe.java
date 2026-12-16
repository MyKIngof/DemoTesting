public class TinhPhiGuiXe {

    public int tinhPhiGuiXe(double soGio) { // double soGio: nhận số giờ gửi xe, cho phép số thập phân như 2.5 giờ.

        if (soGio <= 0 || soGio > 24) {
            throw new IllegalArgumentException("So gio khong hop le");
        }

        if (soGio <= 2) {
            return 5000;
        } else if (soGio <= 8) {
            return 10000;
        } else {
            return 20000;
        }
    }
}