import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TinhPhiGuiXeTest {

    private TinhPhiGuiXe service; //Khai báo biến service.

    @BeforeEach //khởi tạo trước mỗi test.
    public void SetUp() {
        service = new TinhPhiGuiXe();  //Trước mỗi test, tạo một đối tượng TinhPhiGuiXe mới.
    }

    // ===== Kiem tra gia tri bien HL =====

    @Test
    public void HL_bien01() {
        assertEquals(5000, service.tinhPhiGuiXe(0.1));  //assertEquals(expected, actual)
    }

    @Test
    public void HL_bien2() {
        assertEquals(5000, service.tinhPhiGuiXe(2));
    }

    @Test
    public void HL_bien21() {
        assertEquals(10000, service.tinhPhiGuiXe(2.1));
    }

    @Test
    public void HL_bien8() {
        assertEquals(10000, service.tinhPhiGuiXe(8));
    }

    @Test
    public void HL_bien81() {
        assertEquals(20000, service.tinhPhiGuiXe(8.1));
    }

    @Test
    public void HL_bien24() {
        assertEquals(20000, service.tinhPhiGuiXe(24));
    }

    // ===== Kiem tra gia tri bien KHL =====

    @Test
    public void KHL_bien0() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhPhiGuiXe(0);
        });
    }

    @Test
    public void KHL_bien241() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhPhiGuiXe(24.1);
        });
    }

    // ===== Kiem tra phan vung tuong duong =====

    @Test
    public void HL_tuongduong1() {
        assertEquals(5000, service.tinhPhiGuiXe(1));
    }

    @Test
    public void HL_tuongduong2() {
        assertEquals(10000, service.tinhPhiGuiXe(5));
    }

    @Test
    public void HL_tuongduong3() {
        assertEquals(20000, service.tinhPhiGuiXe(12));
    }

    @Test
    public void KHL_tuongduongAm() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhPhiGuiXe(-1);
        });
    }

    @Test
    public void KHL_tuongduongLonHon24() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhPhiGuiXe(25);
        });
    }
}