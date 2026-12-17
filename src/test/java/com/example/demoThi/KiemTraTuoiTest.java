package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraTuoiTest {
    private KiemTraTuoi kiemtra;
    @BeforeEach
    public void SetUp(){
        kiemtra = new KiemTraTuoi();
    }
    @Test
    public void HL_tuoi0(){
        String thucTe = kiemtra.kiemtratuoi(0);
        String mongMuon = "di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoi17(){
        String thucTe = kiemtra.kiemtratuoi(17);
        String mongMuon = "di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoi18(){
        String thucTe = kiemtra.kiemtratuoi(18);
        String mongMuon = "di lam";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoiAm(){
        assertThrows(IllegalArgumentException.class, ()->{kiemtra.kiemtratuoi(-1);});
    }
    @Test
    public void HL_tuoi51(){
        String thucTe = kiemtra.kiemtratuoi(51);
        String mongMuon = "nghi huu";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_DiHoc(){
        String thucTe = kiemtra.kiemtratuoi(10);
        String mongMuon = "di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_DiLam(){
        String thucTe = kiemtra.kiemtratuoi(30);
        String mongMuon = "di lam";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_NghiHuu(){
        String thucTe = kiemtra.kiemtratuoi(100);
        String mongMuon = "nghi huu";
        assertEquals(mongMuon, thucTe);
    }

}