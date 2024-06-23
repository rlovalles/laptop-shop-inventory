package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (outsourcedPartRepository.count() == 0) {
            OutsourcedPart motherboard = new OutsourcedPart();
            motherboard.setCompanyName("Western Governors University");
            motherboard.setName("motherboard");
            motherboard.setInv(5);
            motherboard.setMinimum(0);
            motherboard.setMaximum(100);
            motherboard.setPrice(358.0);
            motherboard.setId(100L);
            outsourcedPartRepository.save(motherboard);

            OutsourcedPart privacyscreen = new OutsourcedPart();
            privacyscreen.setCompanyName("Western Governors University");
            privacyscreen.setName("privacy screen");
            privacyscreen.setInv(5);
            privacyscreen.setMinimum(0);
            privacyscreen.setMaximum(100);
            privacyscreen.setPrice(20.0);
            privacyscreen.setId(200L);
            outsourcedPartRepository.save(privacyscreen);

            OutsourcedPart charger = new OutsourcedPart();
            charger.setCompanyName("Western Governors University");
            charger.setName("charger");
            charger.setInv(5);
            charger.setMinimum(0);
            charger.setMaximum(100);
            charger.setPrice(18.0);
            charger.setId(300L);
            outsourcedPartRepository.save(charger);

            OutsourcedPart keyboard = new OutsourcedPart();
            keyboard.setCompanyName("Western Governors University");
            keyboard.setName("keyboard");
            keyboard.setInv(5);
            keyboard.setMinimum(0);
            keyboard.setMaximum(100);
            keyboard.setPrice(67.0);
            keyboard.setId(400L);
            outsourcedPartRepository.save(keyboard);

            OutsourcedPart ssd = new OutsourcedPart();
            ssd.setCompanyName("Western Governors University");
            ssd.setName("ssd");
            ssd.setInv(5);
            ssd.setMinimum(0);
            ssd.setMaximum(100);
            ssd.setPrice(355.0);
            ssd.setId(500L);
            outsourcedPartRepository.save(ssd);

            List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                System.out.println(part.getName() + " " + part.getCompanyName());
            }
        }

        if (productRepository.count() == 0) {
            Product lenovo = new Product("lenovo", 1300.0, 15);
            Product dell = new Product("dell", 900.0, 15);
            Product asus = new Product("asus", 1900.0, 15);
            Product alienware = new Product("alienware", 2000.0, 15);
            Product macbook = new Product("macbook", 1500.0, 15);
            productRepository.save(lenovo);
            productRepository.save(dell);
            productRepository.save(asus);
            productRepository.save(alienware);
            productRepository.save(macbook);
        }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
