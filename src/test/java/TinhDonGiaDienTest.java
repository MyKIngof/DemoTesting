import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TinhDonGiaDienTest {

    private TinhDonGiaDien service;

    @BeforeEach
    public void SetUp() {
        service = new TinhDonGiaDien();
    }

    // ===== Kiem tra gia tri bien HL =====

    @Test
    public void HL_bien0() {
        assertEquals(1800, service.tinhDonGia(0));
    }

    @Test
    public void HL_bien1() {
        assertEquals(1800, service.tinhDonGia(1));
    }

    @Test
    public void HL_bien50() {
        assertEquals(1800, service.tinhDonGia(50));
    }

    @Test
    public void HL_bien51() {
        assertEquals(2000, service.tinhDonGia(51));
    }

    @Test
    public void HL_bien100() {
        assertEquals(2000, service.tinhDonGia(100));
    }

    @Test
    public void HL_bien101() {
        assertEquals(2500, service.tinhDonGia(101));
    }

    // ===== Kiem tra gia tri bien KHL =====

    @Test
    public void KHL_bienAm1() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhDonGia(-1);
        });
    }

    // ===== Kiem tra phan vung tuong duong =====

    @Test
    public void HL_tuongduong1() {
        assertEquals(1800, service.tinhDonGia(25));
    }

    @Test
    public void HL_tuongduong2() {
        assertEquals(2000, service.tinhDonGia(75));
    }

    @Test
    public void HL_tuongduong3() {
        assertEquals(2500, service.tinhDonGia(150));
    }

    @Test
    public void KHL_tuongduongAm() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhDonGia(-10);
        });
    }
}