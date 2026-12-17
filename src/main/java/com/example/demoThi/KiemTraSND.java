package com.example.demoThi;

public class KiemTraSND {
    public boolean kiemtra(int n){
        if (n < 1 || n > 100)
            throw new IllegalArgumentException("so phai trong khoang 1 -100");
        return true;
    }
}
