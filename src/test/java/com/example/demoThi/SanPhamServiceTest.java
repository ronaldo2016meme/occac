package com.example.demoThi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService sanPhamService ;
    @BeforeEach
    public void SetUp(){
        sanPhamService = new SanPhamService();
    }
    //them
    @Test
    public void HL_tuongduong(){
        Sanpham sp = new Sanpham("sp01","laptop",2026,20000,10,"dientu");
        assertTrue(sanPhamService.thenSanpham(sp));
    }
    @Test
    public void HL_bienSL1(){
        Sanpham sp = new Sanpham("sp02","laptop",2026,20000,1,"dientu");
        assertTrue(sanPhamService.thenSanpham(sp));
    }
    @Test
    public void HL_bienSL200(){
        Sanpham sp = new Sanpham("sp03","laptop",2026,20000,200,"dientu");
        assertTrue(sanPhamService.thenSanpham(sp));
    }
    @Test
    public void HL_bienDG100(){
        Sanpham sp = new Sanpham("sp04","laptop",2026,100,1,"dientu");
        assertTrue(sanPhamService.thenSanpham(sp));
    }
    @Test
    public void HL_bienDG1001(){
        Sanpham sp = new Sanpham("sp05","laptop",2026,1001,1,"dientu");
        assertTrue(sanPhamService.thenSanpham(sp));
    }
    @Test
    public void KHL_bienSL0(){
        assertThrows(IllegalArgumentException.class, ()->sanPhamService.thenSanpham(new Sanpham("sp06","laptop",2026,1001,0,"dientu")));
    }
    @Test
    public void KHL_bienSL201(){
        assertThrows(IllegalArgumentException.class, ()->sanPhamService.thenSanpham(new Sanpham("sp07","laptop",2026,1001,201,"dientu")));
    }
    @Test
    public void KHL_bienDG0(){
        assertThrows(IllegalArgumentException.class, ()->sanPhamService.thenSanpham(new Sanpham("sp08","laptop",2026,0,10,"dientu")));
    }
    @Test
    public void KHL_detrong_ma(){
        assertThrows(IllegalArgumentException.class,()-> sanPhamService.thenSanpham(new Sanpham("","laptop",2026,1001,1,"dientu")));
    }
    @Test
    public void KHL_detrong_ten(){
        assertThrows(IllegalArgumentException.class,()-> sanPhamService.thenSanpham(new Sanpham("sp10","",2026,1001,1,"dientu")));
    }
    @Test
    public void KHL_detrong_danhmuc(){
        assertThrows(IllegalArgumentException.class,()-> sanPhamService.thenSanpham(new Sanpham("sp11","laptop",2026,1001,1,"")));
    }
    @Test
    public void KHL_madatontai(){
        sanPhamService.thenSanpham(new Sanpham("sp12","laptop",2026,1001,1,"dientu"));
        Sanpham trung = new Sanpham("sp12","laptop",2026,1001,1,"dientu");
        assertThrows(IllegalArgumentException.class, ()-> sanPhamService.thenSanpham(trung));
    }
    //sua
    @Test
    public void HL_sua(){
        sanPhamService.thenSanpham(new Sanpham("sp01","ao",2026,1000,10,"aophong"));
        Sanpham spSua = new Sanpham("sp01","ba lo",2026,1000,10,"aophong");
        assertTrue(sanPhamService.suaSanPham(spSua));
    }
    @Test
    public void HL_sua_SL1(){
        sanPhamService.thenSanpham(new Sanpham("sp02","ao",2026,1000,10,"aophong"));
        Sanpham spSua = new Sanpham("sp02","ao",2026,1000,1,"aophong");
        assertTrue(sanPhamService.suaSanPham(spSua));
    }
    @Test
    public void HL_sua_DG1(){
        sanPhamService.thenSanpham(new Sanpham("sp03","ao",2026,1000,10,"aophong"));
        Sanpham spSua = new Sanpham("sp03","ao",2026,1,10,"aophong");
        assertTrue(sanPhamService.suaSanPham(spSua));
    }
    @Test
    public void KHL_sua_SL0(){
        sanPhamService.thenSanpham(new Sanpham("sp04","ao",2026,1000,10,"aophong"));
        assertThrows(IllegalArgumentException.class,()->sanPhamService.suaSanPham(new Sanpham("sp04","ao",2026,1000,0,"aophong")));
    }
    @Test
    public void KHL_sua_DG0(){
        sanPhamService.thenSanpham(new Sanpham("sp05","ao",2026,1000,10,"aophong"));
        assertThrows(IllegalArgumentException.class,()->sanPhamService.suaSanPham(new Sanpham("sp05","ao",2026,0,5,"aophong")));
    }
    @Test
    public void KHL_sua_detrong_ten(){
        sanPhamService.thenSanpham(new Sanpham("sp06","ao",2026,1000,10,"aophong"));
        assertThrows(IllegalArgumentException.class,()->sanPhamService.suaSanPham(new Sanpham("sp06","",2026,1000,0,"aophong")));
    }
    @Test
    public void KHL_sua_detrong_ma(){
        sanPhamService.thenSanpham(new Sanpham("sp07","ao",2026,1000,10,"aophong"));
        assertThrows(IllegalArgumentException.class,()->sanPhamService.suaSanPham(new Sanpham("","ao",2026,1000,0,"aophong")));
    }
    @Test
    public void KHL_sua_detrong_danhmuc(){
        sanPhamService.thenSanpham(new Sanpham("sp04","ao",2026,1000,10,"aophong"));
        assertThrows(IllegalArgumentException.class,()->sanPhamService.suaSanPham(new Sanpham("sp04","ao",2026,1000,0,"")));
    }
    @Test
    public void KHL_sua_makotontai(){
        Sanpham khongco = new Sanpham("sp100","ao",2026,1000,5,"ao");
        assertThrows(IllegalArgumentException.class,()->sanPhamService.suaSanPham(khongco));
    }



}