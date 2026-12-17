package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraDiemTest {
    private KiemTraDiem kiemTraDiem;
    @BeforeEach
    public void SetUp(){
        kiemTraDiem = new KiemTraDiem();
    }
    @Test
    public void HL_diem8(){
        String thucTe = kiemTraDiem.traDiem(8);
        String mongMuon = "xuat xac";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_diem6(){
        String thucTe = kiemTraDiem.traDiem(6);
        String mongMuon = "gioi";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_diem4(){
        String thucTe = kiemTraDiem.traDiem(4);
        String mongMuon = "trung binh";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_diem1(){
        String thucTe = kiemTraDiem.traDiem(1);
        String mongMuon = "kem";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void KHL_diemam(){
        assertThrows(IllegalArgumentException.class,()->{kiemTraDiem.traDiem(-1);});
    }

}