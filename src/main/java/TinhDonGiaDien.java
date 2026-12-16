public class TinhDonGiaDien {

    public int tinhDonGia(int soKWh) {

        if (soKWh < 0) {
            throw new IllegalArgumentException("So kWh khong hop le");
        }

        if (soKWh <= 50) {
            return 1800;
        } else if (soKWh <= 100) {
            return 2000;
        } else {
            return 2500;
        }
    }
}