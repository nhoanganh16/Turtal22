import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SachServiceTest {
    private SachService sachService;
    @BeforeEach
    void setUp() {
        sachService = new SachService();
    }
    @Test
    void updateSach_HL_NXB_1990(){
        sachService.addSach(new Sach("S1", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        Sach sach = new Sach("S1", "Nghi Lon Lam Lon", "Hoang Anh", 1990, 20.000f);
        assertTrue(sachService.updateSach(sach));
    }
    @Test
    void updateSach_HL_NXB_1991(){
        sachService.addSach(new Sach("S2", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        Sach sach = new Sach("S2", "Nghi Lon Lam Lon", "Hoang Anh", 1991, 20.000f);
        assertTrue(sachService.updateSach(sach));
    }
    @Test
    void updateSach_HL_NXB_2024(){
        sachService.addSach(new Sach("S3", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        Sach sach = new Sach("S3", "Nghi Lon Lam Lon", "Hoang Anh", 2024, 20.000f);
        assertTrue(sachService.updateSach(sach));
    }
    @Test
    void updateSach_HL_NXB_2025(){
        sachService.addSach(new Sach("S4", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        Sach sach = new Sach("S4", "Nghi Lon Lam Lon", "Hoang Anh", 2025, 20.000f);
        assertTrue(sachService.updateSach(sach));
    }
    @Test
    void updateSach_KHL_NXB_1989(){
        sachService.addSach(new Sach("S5", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        assertThrows(IllegalArgumentException.class, () -> sachService.updateSach(new Sach("S5", "Nghi Lon Lam Lon", "Hoang Anh", 1989, 20.000f)));
    }
    @Test
    void updateSach_KHL_NXB_2026(){
        sachService.addSach(new Sach("S6", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        assertThrows(IllegalArgumentException.class, () -> sachService.updateSach(new Sach("S6", "Nghi Lon Lam Lon", "Hoang Anh", 2026, 20.000f)));
    }
    @Test
    void updateSach_KHL_botrongmasach(){
        sachService.addSach(new Sach("S7", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        assertThrows(IllegalArgumentException.class, () -> sachService.updateSach(new Sach("", "Nghi Lon Lam Lon", "Hoang Anh", 2025, 20.000f)));
    }
    @Test
    void updateSach_KHL_botrongtensach(){
        sachService.addSach(new Sach("S8", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        assertThrows(IllegalArgumentException.class, () -> sachService.updateSach(new Sach("S8", "", "Hoang Anh", 2025, 20.000f)));
    }
    @Test
    void updateSach_KHL_botrongtacgiasach(){
        sachService.addSach(new Sach("S9", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        assertThrows(IllegalArgumentException.class, () -> sachService.updateSach(new Sach("S9", "Nghi Lon Lam Lon", "", 2025, 20.000f)));
    }
    @Test
    void updateSach_KHL_botrong_giasach(){
        sachService.addSach(new Sach("S10", "Nghi Lon Lam Lon", "Hoang Anh", 1999, 20.000f));
        assertThrows(IllegalArgumentException.class, () -> sachService.updateSach(new Sach("S10", "Nghi Lon Lam Lon", "Hoang Anh", 2025, 0.0f)));
    }






}