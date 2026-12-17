package com.example.demoThi;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> dsSinhvien = new ArrayList<>();
    public void validate(SinhVien sv){
        if (sv == null){
            throw new IllegalArgumentException("khong duoc de trong");
        }
        if (sv.getMaSV() == null || sv.getMaSV().trim().isEmpty() ||
                sv.getTenSV() == null || sv.getTenSV().trim().isEmpty() ||
                sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty()
        ){
            throw new IllegalArgumentException("cac truong khong dc de trong");
        }
        if (sv.getTuoi() < 1){
            throw new IllegalArgumentException("tuoi lon hon 0");
        }
        if (sv.getKyHoc() < 1){
            throw new IllegalArgumentException("hoc ky lon hon 0");
        }
    }
    public boolean themSV(SinhVien sv){
        validate(sv);
        for (SinhVien item : dsSinhvien){
            if (sv.getMaSV().equals(sv.getMaSV())){
                throw new IllegalArgumentException("Ma da ton tai");
            }
        }
        dsSinhvien.add(sv);
        return true;
    }
    public boolean suaSV(SinhVien svMoi){
        validate(svMoi);
        for (SinhVien item: dsSinhvien){
            if (item.getMaSV().equals(svMoi.getMaSV())){
                item.setTenSV(svMoi.getTenSV());
                item.setTuoi(svMoi.getTuoi());
                item.setDiemTrungBinh(svMoi.getDiemTrungBinh());
                item.setKyHoc(svMoi.getKyHoc());
                item.setChuyenNganh(svMoi.getChuyenNganh());
                return true;
            }
        }
        throw new IllegalArgumentException("khong tim thay ma");
    }
}
