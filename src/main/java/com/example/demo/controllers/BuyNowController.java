package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class BuyNowController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/buynow")
    public String buynow(@RequestParam("productID") long theID) {
        long thID = (long) theID;
        Optional<Product> product = productRepository.findById(thID);

        Product object = product.get();
        if (object.getInv() > 0) {
            int decreaseInt = (object.getInv() - 1);
            object.setInv(decreaseInt);
            productRepository.save(object);
            return "successfulpurchase.html";
        } else {
            return "failedpurchase.html";
        }
    }
}
