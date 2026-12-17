package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SoNguyenDuongTest {
    private SoNguyenDuong soNguyenDuong;
    @BeforeEach
    public void SetUp(){
        soNguyenDuong = new SoNguyenDuong();
    }
    @Test
    public void HL_soND1(){
        assertTrue(soNguyenDuong.soND(1));
    }
    @Test
    public void HL_soND2(){
        assertTrue(soNguyenDuong.soND(2));
    }
    @Test
    public void HL_soND49(){
        assertTrue(soNguyenDuong.soND(49));
    }
    @Test
    public void HL_soND50(){
        assertTrue(soNguyenDuong.soND(50));
    }
    @Test
    public void KHL_soND0(){
        assertThrows(IllegalArgumentException.class,()->{soNguyenDuong.soND(0);});
    }
    @Test
    public void KHL_soND51(){
        assertThrows(IllegalArgumentException.class,()->{soNguyenDuong.soND(51);});
    }
    @Test
    public void HL_tuongduong25(){
        assertTrue(soNguyenDuong.soND(25));
    }
    @Test
    public void KHL_soNDam(){
        assertThrows(IllegalArgumentException.class,()->{soNguyenDuong.soND(-1);});
    }
    @Test
    public void KHL_soND100(){
        assertThrows(IllegalArgumentException.class,()->{soNguyenDuong.soND(100);});
    }

}