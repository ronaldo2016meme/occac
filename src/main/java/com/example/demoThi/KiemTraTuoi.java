package com.example.demoThi;

public class KiemTraTuoi {
    public String kiemtratuoi(int tuoi){
        if(tuoi < 0 || tuoi > 100){
            throw new IllegalArgumentException("Tuoi khong hop le");
        }
        if (tuoi >= 50){
            return "Nghi huu";
        }else if (tuoi >= 18){
            return "di lam";
        }else{
            return "di hoc";
        }
    }
}
