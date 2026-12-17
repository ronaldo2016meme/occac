package com.example.demoThi;

public class baide1 {
    public String kiemtratrangthai(int tuoi){
        if(tuoi < 0 || tuoi > 110){
            throw new IllegalArgumentException("Tuoi khong hop le");
        }
        if (tuoi >= 50){
            return "Nghi Huu";
        }else if (tuoi >= 18){
            return "Di lam";
        }else {
            return "di hoc";
        }

    }
}
