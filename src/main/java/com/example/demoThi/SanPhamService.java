package com.example.demoThi;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<Sanpham> dssanpham = new ArrayList<>();

    public void validate(Sanpham sp){
        if (sp == null){
            throw new IllegalArgumentException("San Pham khong duoc de trong");
        }
        //kiem tra cac truong ko de trong
        if (sp.getMa() == null || sp.getMa().trim().isEmpty() ||
                sp.getTen() == null || sp.getTen().trim().isEmpty() ||
                sp.getDanhMuc() == null || sp.getDanhMuc().trim().isEmpty()
        ) {
            throw new IllegalArgumentException("cac truong khong duoc de trong");
        }
        if (sp.getGia() <= 0){
            throw new IllegalArgumentException("gia phai lon hon 0");
        }
        if (sp.getSoLuong() < 1 || sp.getSoLuong() > 200){
            throw new IllegalArgumentException("So luong tu 1 den 200");
        }
    }
    public boolean thenSanpham(Sanpham sp){
        validate(sp);
        for (Sanpham item : dssanpham){
            if (item.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("Ma san pham da ton tai");
            }
        }
        dssanpham.add(sp);
        return true;
    }
    public boolean suaSanPham(Sanpham spMoi){
        validate(spMoi);
        for (Sanpham item: dssanpham){
            if (item.getMa().equals(spMoi.getMa())){
                item.setTen(spMoi.getTen());
                item.setDanhMuc(spMoi.getDanhMuc());
                item.setGia(spMoi.getGia());
                item.setSoLuong(spMoi.getSoLuong());
                item.setNamBaoHanh(spMoi.getNamBaoHanh());
                return true;
            }
        }
        throw new IllegalArgumentException("khong tim thay ma san pham");
    }

}
