import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraTuoiTest {
    private KiemTraTuoi kiemtraTuoi; //khai báo đối tượng để sử dụng trong các bài
    @BeforeEach
    public void SetUp(){
        kiemtraTuoi= new KiemTraTuoi();
    }
    //bien 18, 19, ......
    @Test
    public void HL_tuoi0(){
        String thucTe = kiemtraTuoi.KiemTraTrangThai(0);
        String mongMuon = "Di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoi17(){
        String thucTe = kiemtraTuoi.KiemTraTrangThai(17);
        String mongMuon = "Di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void KHL_tuoiAm(){
        assertThrows(IllegalArgumentException.class, ()->{kiemtraTuoi.KiemTraTrangThai(-1);});
    }
    @Test
    public void HL_tuoi18(){
        String thucTe = kiemtraTuoi.KiemTraTrangThai(18);
        String mongMuon = "Di lam";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoi51(){
        String thucTe = kiemtraTuoi.KiemTraTrangThai(51);
        String mongMuon = "Nghi huu";
        assertEquals(mongMuon, thucTe);
    }
}