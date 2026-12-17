package com.example.demoThi;

public class TinhTuoi {
    public String traTuoi(int tuoi){
        if (tuoi < 0 || tuoi > 100){
            throw new IllegalArgumentException("tuoi khong hop le");
        }
        if (tuoi >= 50){
            return "nghi huu";
        }else if (tuoi >= 18){
            return "di lam";
        }else {
            return "di hoc";
        }
    }

}
