import java.util.ArrayList;
import java.util.List;

public class XeService {
    private List<Xe> danhSach = new ArrayList<>();

    public List<Xe> getDanhSach() {
        return danhSach;
    }
    public void them(Xe xe) {
        danhSach.add(xe);
    }


    //Tim xe theo ma
    public Xe timTheoMa(String maXe) {
        for (Xe x : danhSach) {
            if (maXe != null && maXe.equals(x.getMaXe())) { //kiểm tra mã xe truyền vào có tồn tại và trùng với mã xe trong danh sách hay không.
                return x;
            }
        }
        return null;
    }


    // Sua thong tin xe
    public boolean sua(Xe xeMoi){
        if (xeMoi == null ||
                xeMoi.getGiaBan() < 100 || xeMoi.getGiaBan() > 5000) {
            throw new IllegalArgumentException();
        }

        Xe xeCu = timTheoMa(xeMoi.getMaXe());// tìm chiếc xe cũ trong danh sách dựa vào mã xe của đối tượng mới

        if(xeCu == null){
            throw new IllegalArgumentException();
        }

        xeCu.setTenXe(xeMoi.getTenXe());
        xeCu.setHangXe(xeMoi.getHangXe());         //Không sửa maXe vì mã xe đang được dùng để tìm đối tượng cần sửa.
        xeCu.setNamSanXuat(xeMoi.getNamSanXuat());
        xeCu.setGiaBan(xeMoi.getGiaBan());

        return true;
    }
}
