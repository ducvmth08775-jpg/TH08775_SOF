import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HocLucTest {
    private HocLuc hocLuc;
    @BeforeEach
    void setUp(){
        hocLuc = new HocLuc();
    }
    @Test
    public void bien3_9(){
        assertEquals("Yếu",hocLuc.xepLoai(3.9f));
    }
    @Test
    public void bien4_0(){
        assertEquals("Yếu",hocLuc.xepLoai(4.0f));
    }
    @Test
    public void bien6_0(){
        assertEquals("Trung bình",hocLuc.xepLoai(6.0f));
    }
    @Test
    public void bien8_0(){
        assertEquals("Giỏi",hocLuc.xepLoai(8.0f));
    }
    @Test
    public void bien11_0(){
        assertThrows(IllegalArgumentException.class, ()->hocLuc.xepLoai(11));
    }
}