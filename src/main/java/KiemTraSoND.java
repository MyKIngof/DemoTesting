public class KiemTraSoND {
    //Kiem tra so nguyen duong tu 1 den 50
    public boolean kiemTra(int n){
        if (n < 1 || n > 50)
            throw new IllegalArgumentException("So phai nam trong khoang tu 1 den 50");
        return true;
    }
}
