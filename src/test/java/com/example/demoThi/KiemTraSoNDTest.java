package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraSoNDTest {
    private KiemTraSoND kiemTraSoND;
    @BeforeEach
    public void SetUp(){
        kiemTraSoND = new KiemTraSoND();
    }
    @Test
    public void HL_bien1(){
        assertTrue(kiemTraSoND.kiemtra(1));
    }
    @Test
    public void HL_bien2(){
        assertTrue(kiemTraSoND.kiemtra(2));
    }
    @Test
    public void HL_bien49(){
        assertTrue(kiemTraSoND.kiemtra(49));
    }
    @Test
    public void HL_bien50(){
        assertTrue(kiemTraSoND.kiemtra(50));
    }
    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraSoND.kiemtra(0);});
    }
    @Test
    public void KHL_bien51(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraSoND.kiemtra(51);});
    }
    @Test
    public void HL_tuongduong25(){
        assertTrue(kiemTraSoND.kiemtra(25));
    }
    @Test
    public void KHL_tuonguongAm(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraSoND.kiemtra(-1);});
    }
    @Test
    public void KHL_tuonguong100(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraSoND.kiemtra(100);});
    }

}