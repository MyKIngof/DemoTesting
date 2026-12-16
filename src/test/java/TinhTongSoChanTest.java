import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoChanTest {
    // áp dụng kỹ thuật biên và tương đương
    //bien HL: 1,2,99,100
    //bien ko HL: 0, 101
    private TinhTongSoChan tinhTongSoChan;
    @BeforeEach
    public void SetUp(){
        tinhTongSoChan = new TinhTongSoChan();
    }
    //HL;
    @Test
    public void HL_bien1(){
        int thucTe = tinhTongSoChan.tinhTong(1,2);
        int mongMuon = 2;
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_bien2(){
        int thucTe = tinhTongSoChan.tinhTong(2,2);
        int mongMuon = 2 ;
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, ()->{tinhTongSoChan.tinhTong(0,10);});
    }
    @Test
    public void KHL_bien101(){
        assertThrows(IllegalArgumentException.class, ()->{tinhTongSoChan.tinhTong(101,10);});
    }
    //Tương đương HL
    @Test
    public void HL_tuongduong(){
        int thucTe = tinhTongSoChan.tinhTong(1,10);
        int mongMuon = 30;
        assertEquals(mongMuon, thucTe);
    }
}