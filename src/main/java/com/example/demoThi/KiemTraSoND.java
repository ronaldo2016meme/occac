package com.example.demoThi;

public class KiemTraSoND {
    public boolean kiemtra(int n){
        if(n < 1 || n > 50)
            throw new IllegalArgumentException("So phai trong khoang tu 1 den 100");
        return true;
    }

}
