package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class tuoiTest {
    private tuoi traTuoi;
    @BeforeEach
    public void SetUp(){
        traTuoi = new tuoi();
    }
    @Test
    public void HL_bien18(){
        assertTrue(traTuoi.tratuoi(18));
    }
    @Test
    public void HL_bien60(){
        assertTrue(traTuoi.tratuoi(60));
    }
    @Test
    public void KHL_bien17(){
        assertThrows(IllegalArgumentException.class, ()->{traTuoi.tratuoi(17);});
    }
    @Test
    public void KHL_bien61(){
        assertThrows(IllegalArgumentException.class, ()->{traTuoi.tratuoi(61);});
    }
    @Test
    public void KHL_tuongduongam(){
        assertThrows(IllegalArgumentException.class, ()->{traTuoi.tratuoi(-1);});
    }
}