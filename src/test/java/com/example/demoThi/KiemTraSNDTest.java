package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraSNDTest {
    private KiemTraSND kiemTraSND;
    @BeforeEach
    public void SetUp(){
        kiemTraSND = new KiemTraSND();
    }
    @Test
    public void HL_bien1(){
        assertTrue(kiemTraSND.kiemtra(1));
    }
    @Test
    public void HL_bien2(){
        assertTrue(kiemTraSND.kiemtra(2));
    }
    @Test
    public void HL_bien99(){
        assertTrue(kiemTraSND.kiemtra(99));
    }
    @Test
    public void HL_bien100(){
        assertTrue(kiemTraSND.kiemtra(100));
    }
    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class,()->{kiemTraSND.kiemtra(0);});
    }
    @Test
    public void KHL_bien101(){
        assertThrows(IllegalArgumentException.class,()->{kiemTraSND.kiemtra(101);});
    }
    @Test
    public void KHL_Soam(){
        assertThrows(IllegalArgumentException.class,()->{kiemTraSND.kiemtra(-1);});
    }
    @Test
    public void HL_tuongduong50(){
        assertTrue(kiemTraSND.kiemtra(50));
    }

}