package com.example.demoThi;

public class SoNguyenDuong {
    public boolean soND(int n){
        if (n < 1 || n >50)
            throw new IllegalArgumentException("So phai trong khonag 1 den 50");
            return true;
    }
}
