import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraSoNguyenDuongTest {
    private KiemTraSoNguyenDuong kiemTraSoNguyenDuong;
    @BeforeEach
    void setUp(){
        kiemTraSoNguyenDuong = new KiemTraSoNguyenDuong();
    }
    @Test
    void HL_bien1(){
        assertTrue(kiemTraSoNguyenDuong.KiemTraSoND(1));
    }
    @Test
    void HL_bien2(){
        assertTrue(kiemTraSoNguyenDuong.KiemTraSoND(2));
    }
    @Test
    void HL_bien499(){
        assertTrue(kiemTraSoNguyenDuong.KiemTraSoND(499));
    }
    @Test
    void HL_bien500(){
        assertTrue(kiemTraSoNguyenDuong.KiemTraSoND(500));
    }
    @Test
    void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, () -> kiemTraSoNguyenDuong.KiemTraSoND(0));
    }
    @Test
    void KHL_bien501(){
        assertThrows(IllegalArgumentException.class, () -> kiemTraSoNguyenDuong.KiemTraSoND(501));
    }





}