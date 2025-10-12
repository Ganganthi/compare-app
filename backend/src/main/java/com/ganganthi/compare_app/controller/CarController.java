package com.ganganthi.compare_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ganganthi.compare_app.dto.cars.CarBasicInfo;
import com.ganganthi.compare_app.dto.cars.CarCategory;

@RestController
public class CarController {

    @GetMapping("/")
    public CarBasicInfo getCars() {
        return CarBasicInfo.builder()
            .carCategory(CarCategory.hatch)
            .build();
    }
}
