import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class XeServiceTest {
    private XeService service;
    @BeforeEach
    public void setUp(){
        service= new XeService();

        service.them(new Xe("X01","Honda","Honda",2022,500f));
    }
    public Xe taoXe(float giaBan){
        return new Xe("X01","Yamaha","Yamaha",2024,giaBan); //Hàm này giúp tạo xe mới có cùng mã X01 để sửa xe cũ. và rút gọn việc nhập test
    }

    //HL:
    @Test
    public void HL_bien1(){
        assertTrue(service.sua(taoXe(100f)));
    }
    @Test
    public void HL_bien2(){
        assertTrue(service.sua(taoXe(101f)));
    }
    @Test
    public void HL_bien3(){
        assertTrue(service.sua(taoXe(4999f)));
    }
    @Test
    public void HL_bien4(){
        assertTrue(service.sua(taoXe(5000f)));
    }
    //KHL:
    @Test
    public void HL_bien5(){
        assertThrows(IllegalArgumentException.class,()->
                service.sua(taoXe(99f)));
    }
    @Test
    public void HL_bien6(){
        assertThrows(IllegalArgumentException.class,()->
                service.sua(taoXe(5001f)));
    }
    //Phan vung tuong duong
    @Test
    public void HL_tuongduong1(){
        assertTrue(service.sua(taoXe(1000f)));
    }
    @Test
    public void KHL_tuongduong1(){
        assertThrows(IllegalArgumentException.class,()->
                service.sua(taoXe(50f)));
    }
    @Test
    public void KHL_tuongduong2(){
        assertThrows(IllegalArgumentException.class,()->
                service.sua(taoXe(6000f)));
    }
    //Validate
    @Test
    public void Validate_maXeKhongTonTai(){
        Xe xe= new Xe("X99","Yamaha","Yamaha",2024,500f);
        assertThrows(IllegalArgumentException.class, ()->
                service.sua(xe));
    }
    //Kiểm tra chức năng sửa thành cong
    @Test
    public void suaThanhCong(){
        Xe xeMoi = taoXe(1000f);

        assertTrue(service.sua(xeMoi)); //kiểm tra sửa thành công.

        assertEquals("Yamaha", service.timTheoMa("X01").getTenXe()); //kiểm tra thông tin sau khi sửa có đúng
        assertEquals("Yamaha", service.timTheoMa("X01").getHangXe());
        assertEquals(2024, service.timTheoMa("X01").getNamSanXuat());
        assertEquals(1000f, service.timTheoMa("X01").getGiaBan(), 0.001f);
    }
}
