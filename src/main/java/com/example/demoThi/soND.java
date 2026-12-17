package com.example.demoThi;

public class soND {
    public boolean kiemtra(int n){
        if(n < 1 || n > 50)
            throw new IllegalArgumentException("So phai nam trong khoang 1 den 50");
        return true;
    }
}
