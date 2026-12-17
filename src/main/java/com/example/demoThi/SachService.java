package com.example.demoThi;

import java.util.ArrayList;
import java.util.List;

public class SachService {
    private List<Sach> dssach = new ArrayList<>();

    public void validate(Sach Sa){
        if(Sa == null){
            throw new IllegalArgumentException("khong dc de trong");
        }
        if (Sa.getMaSach() == null || Sa.getMaSach().trim().isEmpty() ||
                Sa.getTenSach() == null || Sa.getTenSach().trim().isEmpty() ||
                Sa.getTacGia() == null || Sa.getTacGia().trim().isEmpty()
        ){
            throw new IllegalArgumentException("Cac truong khong duoc de trong");
        }
        if (Sa.getGia() < 1){
            throw new IllegalArgumentException("Gia phai lon hon 0");
        }
    }
    public boolean ThemSach(Sach Sa){
        validate(Sa);
        for (Sach item : dssach){
            if (item.getMaSach().equals(Sa.getMaSach())){
                throw new IllegalArgumentException("Ma da ton tai");
            }
        }
        dssach.add(Sa);
        return true;
    }
    public boolean suaSach(Sach SA){
        validate(SA);
        for (Sach item : dssach){
            if (item.getMaSach().equals(SA.getMaSach())){
                item.setTenSach(SA.getTenSach());
                item.setTacGia(SA.getTacGia());
                item.setNamXuatBan(SA.getNamXuatBan());
                item.setGia(SA.getGia());
                return true;
            }
        }
        throw new IllegalArgumentException("khong tim thay ma");
    }
}
