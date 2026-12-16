import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    private List<NhanVien> danhSach= new ArrayList<>();

    public List<NhanVien> getDanhSach(){
        return danhSach;
    }
    private boolean isTrong(String s){
        return s == null||s.trim().isEmpty();
    }
    public boolean them(NhanVien nv){
        if(nv ==null
            ||isTrong(nv.getMaNV())
            || isTrong(nv.getHoTen())
            || isTrong(nv.getPhongBan())){
            throw new IllegalArgumentException();
        }

        if(nv.getTuoi() < 18 || nv.getTuoi() > 60){
            throw new IllegalArgumentException();
        }

        danhSach.add(nv);
        return true;
    }
}
