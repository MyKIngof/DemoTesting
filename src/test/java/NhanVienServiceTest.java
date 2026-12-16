import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class NhanVienServiceTest {
    private NhanVienService nhanVienService;

    @BeforeEach
    public void SetUp(){
        nhanVienService= new NhanVienService();
    }
    // HL:18,19,59,60
    // KHL: 17,61


    //HL
    @Test
    public void HL_bien18() {
        assertTrue(nhanVienService.them(
                new NhanVien("NV01","An",18,1000,"IT")));
    }
    @Test
    public void HL_bien19() {
        assertTrue(nhanVienService.them(
                new NhanVien("NV02","Binh",19,1000,"IT")));
    }
    @Test
    public void HL_bien59() {
        assertTrue(nhanVienService.them(
                new NhanVien("NV03","Cuong",59,1000,"IT")));
    }
    @Test
    public void HL_bien60() {
        assertTrue(nhanVienService.them(
                new NhanVien("NV04","Duong",60,1000,"IT")));
    }

    // KHL
    @Test
    public void KHL_bien17() {
        assertThrows(IllegalArgumentException.class, ()->{
            nhanVienService.them(
                new NhanVien("NV05","An",17,1000,"IT"));
        });
    }
    @Test
    public void KHL_bien61() {
        assertThrows(IllegalArgumentException.class, ()->{
            nhanVienService.them(
                    new NhanVien("NV06","An",61,1000,"IT"));
        });
    }

    //Tuong duong
    @Test
    public void testTuoiHopLe() {
        assertTrue(nhanVienService.them(
                new NhanVien("NV07","an",30,1000,"IT")));
    }
    @Test
    public void testTuoiAm() {
        assertThrows(IllegalArgumentException.class, ()->{
            nhanVienService.them(
                    new NhanVien("NV08","An",-1,1000,"IT"));
        });
    }
    @Test
    public void testTuoiQuaCao() {
        assertThrows(IllegalArgumentException.class, ()->{
            nhanVienService.them(
                    new NhanVien("NV09","An",100,1000,"IT"));
        });
    }
    // Validate-Kiem tra string
    @Test
    public void testValiMaNVNull() {
        assertThrows(IllegalArgumentException.class, ()->{
            nhanVienService.them(
                    new NhanVien(null,"An",30,1000,"IT"));
        });
    }
    @Test
    public void testValiHoTenRong() {
        assertThrows(IllegalArgumentException.class, ()->{
            nhanVienService.them(
                    new NhanVien("NV010","",30,1000,"IT"));
        });
    }
    @Test
    public void testValiPhongBanTrong() {
        assertThrows(IllegalArgumentException.class, ()->{
            nhanVienService.them(
                    new NhanVien("NV11","An",30,1000," "));
        });
    }


}
