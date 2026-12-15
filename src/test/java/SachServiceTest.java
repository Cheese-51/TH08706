import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SachServiceTest {
    private SachService ds;
    @BeforeEach
    void setUp() {
        ds = new SachService();
        ds.them(new Sach("MS001","MEO","HaChi",2009,35000));
    }
    @Test
    public void HL_Bien1990(){
        Sach s = new Sach("MS001","MEO","HaChi",1990,35000);
        assertTrue(ds.sua(s));
    }
    @Test
    public void HL_Bien2025(){
        Sach s = new Sach("MS001","MEO","HaChi",2025,35000);
        assertTrue(ds.sua(s));
    }
    @Test
    public void HL_Bien1991(){
        Sach s = new Sach("MS001","MEO","HaChi",1991,35000);
        assertTrue(ds.sua(s));
    }
    @Test
    public void HL_Bien2024(){
        Sach s = new Sach("MS001","MEO","HaChi",2024,35000);
        assertTrue(ds.sua(s));
    }
    @Test
    public void KHL_Bien2026(){
        Sach s = new Sach("MS001","MEO","HaChi",2026,35000);
        assertThrows(IllegalArgumentException.class,()->ds.sua(s));
    }
    @Test
    public void KHL_MaTrong(){
        Sach s = new Sach(" ","MEO","HaChi",2026,35000);
        assertThrows(IllegalArgumentException.class,()->ds.sua(s));
    }
    @Test
    public void KHL_TenTacGiaTrong(){
        Sach s = new Sach("MS001","MEO"," ",2026,35000);
        assertThrows(IllegalArgumentException.class,()->ds.sua(s));
    }
    @Test
    public void KHL_TenSachTrong(){
        Sach s = new Sach("MS001"," ","HaChi",2026,35000);
        assertThrows(IllegalArgumentException.class,()->ds.sua(s));
    }
}