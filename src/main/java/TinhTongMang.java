public class TinhTongMang {

    public int tinhTong(int[] mang) { //nhận một mảng số nguyên.

        if (mang == null) {
            throw new IllegalArgumentException("Mang khong duoc null");
        }

        int tong = 0; //Tạo biến tong để lưu kết quả cộng dồn.

        for (int i = 0; i < mang.length; i++) {

            if (mang[i] < 1 || mang[i] > 1000) {
                throw new IllegalArgumentException(
                        "Phan tu phai tu 1 den 1000");
            }

            tong += mang[i];
        }

        return tong;
    }
}