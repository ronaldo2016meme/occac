package com.example.demoThi;

public class tuoi {
    public  boolean tratuoi(int tuoi){
        if (tuoi < 18 || tuoi > 60){
            throw new IllegalArgumentException("tuoi trong khoang 18 den 60");
        }
        return true;
    }
}
