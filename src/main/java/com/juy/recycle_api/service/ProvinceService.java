package com.juy.recycle_api.service;

import com.juy.recycle_api.domain.Province;
import com.juy.recycle_api.repository.ProvinceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ProvinceService {

    private final ProvinceRepository provinceRepository;

    public ProvinceService(ProvinceRepository provinceRepository) {
        this.provinceRepository = provinceRepository;
    }

    public Iterable<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }
}
