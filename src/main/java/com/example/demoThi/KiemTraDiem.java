package com.example.demoThi;

public class KiemTraDiem {
    public String traDiem(int diem){
        if (diem < 1 || diem > 10){
            throw new IllegalArgumentException("diem tu 1 den 10");
        }
        if (diem >= 8){
            return "xuat xac";
        }else if (diem >= 6){
            return "gioi";
        }else if(diem >= 4){
            return "trung binh";
        }else {
            return "kem";
        }
    }
}
