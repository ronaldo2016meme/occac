package com.example.demoThi;

public class de1 {
    public int tinhtong(int a, int b) {
        if (a < 1 || b > 100 || a > b)
            throw new IllegalArgumentException("chi nhan cac so tu 1 den 100");
        int tong = 0;
        for (int i = a; i <= b; i++) {
            if (i % 2 == 0) {//kiem tra so chan
                tong += i;
            }
        }
        return tong;
    }
}
