package com.juy.recycle_api.web.controllers;

import com.juy.recycle_api.domain.Province;
import com.juy.recycle_api.service.ProvinceService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5174") // Permite peticiones desde localhost:3000
public class ProvinceController {

	private final ProvinceService provinceService;

	public ProvinceController(ProvinceService provinceService) {
		this.provinceService = provinceService;
	}


	@CrossOrigin(origins = "http://localhost:5173") // Permite CORS solo para este método
	@GetMapping("/provinces")
	public Iterable<Province> getAllProvinces(){
		return provinceService.getAllProvinces();
	}


}




