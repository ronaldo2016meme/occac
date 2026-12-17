package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService baiHatService;
    @BeforeEach
    public void SetUp(){
        baiHatService = new BaiHatService();
    }
    @Test
    public void HL_tuongduong(){
        BaiHat bh = new BaiHat("bh1","trong mua","linh",5,"rock");
        assertTrue(baiHatService.themBH(bh));
    }
    @Test
    public void HL_bienTL250(){
        BaiHat bh = new BaiHat("bh2","trong mua","linh",2.50f,"rock");
        assertTrue(baiHatService.themBH(bh));
    }
    @Test
    public void HL_bienTL7(){
        BaiHat bh = new BaiHat("bh3","trong mua","linh",7,"rock");
        assertTrue(baiHatService.themBH(bh));
    }
    @Test
    public void KHL_bien8(){
        assertThrows(IllegalArgumentException.class,()->baiHatService.themBH(new BaiHat("bh3","trong mua","linh",8,"rock")));
    }
    @Test
    public void KHL_bien1(){
        assertThrows(IllegalArgumentException.class,()->baiHatService.themBH(new BaiHat("bh4","trong mua","linh",1,"rock")));
    }
    @Test
    public void KHL_detrong_ma(){
        assertThrows(IllegalArgumentException.class,()->baiHatService.themBH(new BaiHat("","trong mua","linh",5,"rock")));
    }
    @Test
    public void KHL_maTonTai(){
        baiHatService.themBH(new BaiHat("bh6","trong mua","linh",5,"rock"));
        BaiHat trung = new BaiHat("bh6","trong mua","linh",5,"rock");
        assertThrows(IllegalArgumentException.class, ()->baiHatService.themBH(trung));
    }

}