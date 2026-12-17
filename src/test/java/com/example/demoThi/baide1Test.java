package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class baide1Test {
    private baide1 baide1;
    @BeforeEach
    public void SetUp(){
        baide1 = new baide1();
    }
    //bien
    @Test
    public void HL_tuoi0(){
        String thucTe = baide1.kiemtratrangthai(0);
        String mongMuon = "di hoc";
        assertEquals(thucTe,mongMuon);
    }
    @Test
    public void HL_tuoi18(){
        String thucTe = baide1.kiemtratrangthai(18);
        String mongMuon = "Di lam";
        assertEquals(thucTe,mongMuon);
    }
    @Test
    public void HL_tuoiAM(){
        assertThrows(IllegalArgumentException.class, ()->{baide1.kiemtratrangthai(-1);});
    }
    @Test
    public void HL_tuoi17(){
        String thucTe = baide1.kiemtratrangthai(17);
        String mongMuon = "Di lam";
        assertEquals(thucTe,mongMuon);
    }
    @Test
    public void HL_tuoi51(){
        String thucTe = baide1.kiemtratrangthai(51);
        String mongMuon = "Nghi Huu";
        assertEquals(thucTe,mongMuon);
    }

}