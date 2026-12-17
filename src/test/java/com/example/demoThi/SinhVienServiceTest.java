package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private SinhVienService sinhVienService;
    @BeforeEach
    public void SetUp(){
        sinhVienService = new SinhVienService();
    }
    @Test
    public void HL_suaten(){
        sinhVienService.themSV(new SinhVien("SV1","HungGay",1,5,2,"CNTT"));
        SinhVien sua = new SinhVien("SV1","Hung",1,5,2,"CNTT");
        assertTrue(sinhVienService.suaSV(sua));
    }
    @Test
    public void HL_suatuoi(){
        sinhVienService.themSV(new SinhVien("SV2","HungGay",1,5,2,"CNTT"));
        SinhVien sua = new SinhVien("SV2","HungGay",10,5,2,"CNTT");
        assertTrue(sinhVienService.suaSV(sua));
    }
    @Test
    public void HL_suadiem(){
        sinhVienService.themSV(new SinhVien("SV3","HungGay",1,5,2,"CNTT"));
        SinhVien sua = new SinhVien("SV3","Hung",1,10,2,"CNTT");
        assertTrue(sinhVienService.suaSV(sua));
    }
    @Test
    public void KHL_suatuoi(){
        sinhVienService.themSV(new SinhVien("SV4","HungGay",1,5,2,"CNTT"));
        assertThrows(IllegalArgumentException.class,()->sinhVienService.suaSV(new SinhVien("SV4","HungGay",0,5,2,"CNTT")));
    }
    @Test
    public void KHL_suahocky(){
        sinhVienService.themSV(new SinhVien("SV5","HungGay",1,5,2,"CNTT"));
        assertThrows(IllegalArgumentException.class,()->sinhVienService.suaSV(new SinhVien("SV5","HungGay",0,5,0,"CNTT")));
    }
    @Test
    public void KHL_detrong_ma(){
        sinhVienService.themSV(new SinhVien("SV6","HungGay",1,5,2,"CNTT"));
        assertThrows(IllegalArgumentException.class,()->sinhVienService.suaSV(new SinhVien("","HungGay",0,5,0,"CNTT")));
    }
    @Test
    public void KHL_makongtontai(){
        SinhVien sv = new SinhVien("SV600","HungGay",1,5,2,"CNTT");
        assertThrows(IllegalArgumentException.class,()->sinhVienService.suaSV(sv));
    }

}