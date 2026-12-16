public class TinhTongSoChan {
    //Bài toán tính tổng các số chẵn từ 1 đến 100
    public int tinhTong(int a, int b) {
        if(a < 1 || b > 100 || a > b) //a là số bắt đầu, b là số kết thúc
            throw new IllegalArgumentException("Chỉ nhận các số từ 1 đến 100");
        int tong = 0; //Tạo biến tong để cộng dồn các số chẵn.
        for( int i = a; i <= b; i++){
            if(i%2==0){// kiểm tra so chẵn
                tong +=i; //. Cộng dồn
            }
        }
        return tong;
    }
    // về nhà tính tổng các số lẻ cho cô
}
