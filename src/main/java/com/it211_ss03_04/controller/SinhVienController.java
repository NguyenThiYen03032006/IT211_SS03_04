package com.it211_ss03_04.controller;

import com.it211_ss03_04.model.SinhVien;
import com.it211_ss03_04.repository.SinhVienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class SinhVienController {

    @Autowired
    private SinhVienRepository sinhVienRepository;

    @GetMapping(value = "/sinhvien", produces = {"application/json", "application/xml"})
    public List<SinhVien> getSinhVien() {
        return sinhVienRepository.findAll();
    }

    @PostMapping(value = "/sinhvien", consumes = {"application/json", "application/xml"}, produces = {"application/json", "application/xml"})
    public SinhVien addSinhVien(@RequestBody SinhVien sinhVien) {
        return sinhVienRepository.save(sinhVien);
    }
}

