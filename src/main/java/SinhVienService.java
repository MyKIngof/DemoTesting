import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> danhSach= new ArrayList<>();

    public List<SinhVien> getDanhSach(){
        return danhSach;
    }
    public void them (SinhVien sv){
        danhSach.add(sv);
    }


    private boolean isTrong(String s){
        return s == null || s.trim().isEmpty();
    }


    public boolean sua(SinhVien svMoi){
        if (svMoi == null
                || isTrong(svMoi.getMaSV())
                || isTrong(svMoi.getTen())
                || isTrong(svMoi.getChuyenNganh())) {
            throw new IllegalArgumentException();
        }

        if(svMoi.getDiemTrungBinh() <0|| svMoi.getDiemTrungBinh() >10){
            throw new IllegalArgumentException();
        }

        //   6. Tìm sinh viên và sửa
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaSV().equals(svMoi.getMaSV())) {
                danhSach.set(i, svMoi);
                return true;
            }
        }
        return false;
    }
}
