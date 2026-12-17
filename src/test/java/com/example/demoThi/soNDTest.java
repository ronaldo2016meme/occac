package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class soNDTest {
    private soND soND;
    @BeforeEach
    public void SetUp(){
        soND = new soND();
    }
    //bien HL: 1,2,49,50 -KHL 0,51
    @Test
    public void HL_bien1(){
        assertTrue(soND.kiemtra(1));
    }
    @Test
    public void HL_bien2(){
        assertTrue(soND.kiemtra(2));
    }
    @Test
    public void HL_bien49(){
        assertTrue(soND.kiemtra(49));
    }
    @Test
    public void HL_bien50(){
        assertTrue(soND.kiemtra(50));
    }
    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, ()->{soND.kiemtra(0);});
    }
    @Test
    public void KHL_bien51(){
        assertThrows(IllegalArgumentException.class, ()->{soND.kiemtra(51);});
    }
    //Tuongduong
    @Test
    public void HL_tuongduong(){
        assertTrue(soND.kiemtra(25));
    }
}