package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SachServiceTest {
    private SachService sachService;
    @BeforeEach
    public void SetUp(){
        sachService = new SachService();
    }
    @Test
    public void HL_sua(){
        sachService.ThemSach(new Sach("sp1","Vang","An",1990,100));
        Sach SAsua = new Sach("sp1","Vang","An",2025,100);
        assertTrue(sachService.suaSach(SAsua));
    }
    @Test
    public void HL_sua_gia(){
        sachService.ThemSach(new Sach("sp2","Vang","An",1990,100));
        Sach SAsua = new Sach("sp2","Vang","An",1990,1);
        assertTrue(sachService.suaSach(SAsua));
    }
    @Test
    public void HL_sua_ten(){
        sachService.ThemSach(new Sach("sp3","Vang","An",1990,100));
        Sach SAsua = new Sach("sp3","dong","An",1990,100);
        assertTrue(sachService.suaSach(SAsua));
    }
    @Test
    public void KHL_sua_gia0(){
        sachService.ThemSach(new Sach("sp4","Vang","An",1990,100));
        assertThrows(IllegalArgumentException.class,()-> sachService.suaSach(new Sach("sp4","Vang","An",1990,0)));
    }
    @Test
    public void KHL_detrongten(){
        sachService.ThemSach(new Sach("sp5","Vang","An",1990,100));
        assertThrows(IllegalArgumentException.class,()-> sachService.suaSach(new Sach("sp5","","An",1990,0)));
    }
    @Test
    public void KHL_detrongma(){
        sachService.ThemSach(new Sach("sp6","Vang","An",1990,100));
        assertThrows(IllegalArgumentException.class,()-> sachService.suaSach(new Sach("","","An",1990,0)));
    }
    @Test
    public void KHL_makhongtontai(){
        Sach khongco = new Sach("sp1000","Vang","An",1990,100);
        assertThrows(IllegalArgumentException.class,()-> sachService.suaSach(khongco));
    }


}