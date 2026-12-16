
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {

    private SinhVienService service; //tạo biến để sử dụng chức năng sửa sinh viên.

    @BeforeEach
    public void setUp() {
        service = new SinhVienService(); //tạo danh sách sinh viên mới.

        // Tao san sinh vien de kiem tra chuc nang sua
        service.them(new SinhVien("SV01", "An", 20, 7.0f, 2, "CNTT"));
    }

    // Ham tao sinh vien de test
    public SinhVien taoSinhVien(float diem) {
        return new SinhVien("SV01", "Binh", 21, diem, 3, "KTPM");
    }


    // =====================================
    // 1. KIEM THU BIEN - HOP LE (HL)
    // =====================================

    @Test
    public void HL_bien1() {
        assertTrue(service.sua(taoSinhVien(0f)));
    }

    @Test
    public void HL_bien2() {
        assertTrue(service.sua(taoSinhVien(0.1f)));
    }

    @Test
    public void HL_bien3() {
        assertTrue(service.sua(taoSinhVien(9.9f)));
    }

    @Test
    public void HL_bien4() {
        assertTrue(service.sua(taoSinhVien(10f)));
    }


    // =====================================
    // 2. KIEM THU BIEN - KHONG HOP LE (KHL)
    // =====================================

    @Test
    public void KHL_bien1() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(taoSinhVien(-0.1f)));
    }

    @Test
    public void KHL_bien2() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(taoSinhVien(10.1f)));
    }


    // =====================================
    // 3. PHAN VUNG TUONG DUONG
    // =====================================

    @Test
    public void HL_tuongduong() {
        assertTrue(service.sua(taoSinhVien(5f)));
    }

    @Test
    public void KHL_tuongduong1() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(taoSinhVien(-1f)));
    }

    @Test
    public void KHL_tuongduong2() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(taoSinhVien(11f)));
    }


// Validate - Kiem tra String

    @Test
    public void testValiMaSVNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(
                    new SinhVien(null, "Binh", 21, 5f, 3, "KTPM"));
        });
    }

    @Test
    public void testValiTenRong() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(
                    new SinhVien("SV01", "", 21, 5f, 3, "KTPM"));
        });
    }

    @Test
    public void testValiChuyenNganhTrong() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(
                    new SinhVien("SV01", "Binh", 21, 5f, 3, " "));
        });
    }


    // =====================================
    // 8. KIEM TRA CHUC NANG SUA THANH CONG
    // =====================================

    @Test
    public void suaThanhCong() {
        SinhVien svMoi = taoSinhVien(8f);

        assertTrue(service.sua(svMoi));

        assertEquals("Binh", service.getDanhSach().get(0).getTen());
        assertEquals(21, service.getDanhSach().get(0).getTuoi());
        assertEquals(8f, service.getDanhSach().get(0).getDiemTrungBinh(), 0.001f);// Sai số cho phép khi so sánh số thực float.
        assertEquals(3, service.getDanhSach().get(0).getKyHoc());
        assertEquals("KTPM", service.getDanhSach().get(0).getChuyenNganh());
    }
}
