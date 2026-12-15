import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraSoNguyenTest {
    private KiemTraSoNguyen sn;
    @BeforeEach
    void setUp() {
        sn = new KiemTraSoNguyen();
    }
    @Test
    public void HL_Bien1(){
        assertTrue(sn.kiemTraSoNguyen(1));
    }

    @Test
    public void HL_Bien100(){
        assertTrue(sn.kiemTraSoNguyen(100));
    }
    @Test
    public void HL_Bien2(){
        assertTrue(sn.kiemTraSoNguyen(2));
    }
    @Test
    public void HL_Bien99(){
        assertTrue(sn.kiemTraSoNguyen(99));
    }
    @Test
    public void KHL_Bien0(){
        assertThrows(IllegalArgumentException.class,()->sn.kiemTraSoNguyen(0));
    }
}