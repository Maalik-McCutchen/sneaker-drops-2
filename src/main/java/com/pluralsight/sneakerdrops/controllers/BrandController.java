package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Brand;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/brands")

public class BrandController {

    @GetMapping
    public List<Brand> getAll() {

        List<Brand> brands = new ArrayList<>();

        brands.add(new Brand());

        return brands;
    }


}
