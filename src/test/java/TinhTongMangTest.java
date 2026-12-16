import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TinhTongMangTest {

    private TinhTongMang service;

    @BeforeEach
    public void SetUp() {
        service = new TinhTongMang();
    }

    // ===== Kiem tra gia tri bien HL =====

    @Test
    public void HL_bien1() {
        assertEquals(1, service.tinhTong(new int[]{1}));
    }

    @Test
    public void HL_bien2() {
        assertEquals(2, service.tinhTong(new int[]{2}));
    }

    @Test
    public void HL_bien999() {
        assertEquals(999, service.tinhTong(new int[]{999}));
    }

    @Test
    public void HL_bien1000() {
        assertEquals(1000, service.tinhTong(new int[]{1000}));
    }

    // ===== Kiem tra gia tri bien KHL =====

    @Test
    public void KHL_bien0() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhTong(new int[]{0});
        });
    }

    @Test
    public void KHL_bien1001() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhTong(new int[]{1001});
        });
    }

    // ===== Kiem tra tinh tong nhieu phan tu =====

    @Test
    public void HL_tongNhieuPhanTu() {
        assertEquals(6, service.tinhTong(new int[]{1, 2, 3}));
    }

    @Test
    public void HL_tongLonHon1000() {
        assertEquals(2000, service.tinhTong(new int[]{1000, 1000}));
    }

    // ===== Kiem tra phan vung tuong duong =====

    @Test
    public void HL_tuongduong() {
        assertEquals(1500, service.tinhTong(new int[]{500, 1000}));
    }

    @Test
    public void KHL_tuongduong() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhTong(new int[]{-5});
        });
    }

    // ===== Kiem tra mang dac biet =====

    @Test
    public void HL_mangRong() {
        assertEquals(0, service.tinhTong(new int[]{}));
    }

    @Test
    public void KHL_mangNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.tinhTong(null);
        });
    }
}