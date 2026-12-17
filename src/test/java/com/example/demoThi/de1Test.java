package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class de1Test {
    private de1 de1;
    @BeforeEach
    public void Setup(){
        de1 = new de1();
    }
    //HL
    @Test
    public void HL_bien1(){
        int thucTe = de1.tinhtong(1,2);
        int mongMuon = 2;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_bien2(){
        int thucTe = de1.tinhtong(2,2);
        int mongMuon = 2;
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, ()->{de1.tinhtong(0,10);});
    }
    @Test
    public void KHL_bien101(){
        assertThrows(IllegalArgumentException.class, ()->{de1.tinhtong(101,10);});
    }
    //tuong dương HL
    @Test
    public void HL_tuongduong(){
        int thucTe = de1.tinhtong(1,10);
        int mongMuon = 30;
        assertEquals(mongMuon, thucTe);
    }

}