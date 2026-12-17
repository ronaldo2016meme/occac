package com.example.demoThi;

import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsBaiHat = new ArrayList<>();

    public void validate(BaiHat bh){
        if (bh == null ){
            throw new IllegalArgumentException("khong duoc de trong");
        }
        if (bh.getMa() == null || bh.getMa().trim().isEmpty() ||
                bh.getTen() == null || bh.getTen().trim().isEmpty() ||
                bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty() ||
                bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()
        ){
            throw new IllegalArgumentException("cac truong khong de trong");
        }
        if (bh.getThoiLuong() < 2.50f || bh.getThoiLuong() > 7f){
            throw new IllegalArgumentException("thoi luong trong khoang 2p50 den 7p");
        }
    }
    public boolean themBH(BaiHat bh){
        validate(bh);
        for (BaiHat item : dsBaiHat){
            if (bh.getMa().equals(bh.getMa())){
                throw new IllegalArgumentException("ma da don tai");
            }
        }
        dsBaiHat.add(bh);
        return true;
    }
}
