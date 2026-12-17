package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTuoiTest {
    private TinhTuoi tinhTuoi;
    @BeforeEach
    public void SetUp(){
        tinhTuoi = new TinhTuoi();
    }
    @Test
    public void HL_tuoi0(){
        String thucTe = tinhTuoi.traTuoi(0);
        String mongMuon = "di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoi17(){
        String thucTe = tinhTuoi.traTuoi(17);
        String mongMuon = "di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoi51(){
        String thucTe = tinhTuoi.traTuoi(51);
        String mongMuon = "nghi huu";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoiAm(){
        assertThrows(IllegalArgumentException.class,()->{tinhTuoi.traTuoi(-1);});
    }
    @Test
    public void HL_dihoc(){
        String thucTe = tinhTuoi.traTuoi(10);
        String mongMuon = "di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_dilam(){
        String thucTe = tinhTuoi.traTuoi(18);
        String mongMuon = "di lam";
        assertEquals(mongMuon, thucTe);
    }

}