package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TongSoChanTest {
    private TongSoChan tongSoChan;
    @BeforeEach
    public void SetUp(){
        tongSoChan = new TongSoChan();
    }
    @Test
    public void HL_bien1(){
        int thucTe = tongSoChan.tinhtong(1,2);
        int mongMuon = 2;
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_bien2(){
        int thucTe = tongSoChan.tinhtong(2,2);
        int mongMuon = 2;
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, ()->{tongSoChan.tinhtong(0,10);});
    }
    @Test
    public void KHL_bien101(){
        assertThrows(IllegalArgumentException.class, ()->{tongSoChan.tinhtong(101,10);});
    }
    @Test
    public void HL_tuongDuong(){
        int thucTe = tongSoChan.tinhtong(1,10);
        int mongMuon = 30;
        assertEquals(mongMuon, thucTe);
    }


}