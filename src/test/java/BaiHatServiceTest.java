import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService service;
    @BeforeEach
    void setUp(){
        service=new BaiHatService();
    }
    @Test
    public void HL_Bien2_00(){
        BaiHat bh = new BaiHat("BH01","Dom Dom","Duc",2.00f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_Bien2_01(){
        BaiHat bh = new BaiHat("BH01","Dom Dom","Duc",2.01f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_Bien5_58(){
        BaiHat bh = new BaiHat("BH01","Dom Dom","Duc",5.58f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_Bien5_59(){
        BaiHat bh = new BaiHat("BH01","Dom Dom","Duc",5.59f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void KHL_Bien6_00(){
        BaiHat bh = new BaiHat("BH01","Dom Dom","Duc",6.00f,"pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
}