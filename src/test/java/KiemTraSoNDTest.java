import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraSoNDTest {
    private KiemTraSoND kiemTraSoND;
    @BeforeEach
    public void SetUp(){
        kiemTraSoND=new KiemTraSoND();
    }
    //bien Hl 1,2,49,50 KHL: 0,51
    @Test
    public void HL_bien1(){
        assertTrue(kiemTraSoND.kiemTra(1));
    }
    @Test
    public void HL_bien2(){
        assertTrue(kiemTraSoND.kiemTra(2));
    }
    @Test
    public void HL_bien49(){
        assertTrue(kiemTraSoND.kiemTra(49));
    }
    @Test
    public void HL_bien50(){
        assertTrue(kiemTraSoND.kiemTra(50));
    }
    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraSoND.kiemTra(0);});
    }
    @Test
    public void KHL_bien51(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraSoND.kiemTra(51);});
    }
    //tuong duong
    @Test
    public void HL_tuongduong(){
        assertTrue(kiemTraSoND.kiemTra(25));
    }
    @Test
    public void KHL_tuongduongAm(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraSoND.kiemTra(-1);});
    }
    @Test
    public void KHL_tuongduong100(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraSoND.kiemTra(100);});
    }

}