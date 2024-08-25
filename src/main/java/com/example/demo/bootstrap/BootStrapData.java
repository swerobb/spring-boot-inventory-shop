package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
//import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
//import com.example.demo.service.OutsourcedPartService;
//import com.example.demo.service.OutsourcedPartServiceImpl;
//import com.example.demo.service.ProductService;
//import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
//import java.util.Optional;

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
    public void run(String... args)  {

        // Check if repositories are empty before adding sample inventory
        if (partRepository.count() == 0 && productRepository.count() == 0) {

            // Added sample parts
            OutsourcedPart part1 = new OutsourcedPart();
            part1.setCompanyName("Sunny Sneakers Co.");
            part1.setName("Sneaker Laces");
            part1.setInv(100);
            part1.setPrice(5.0);
            part1.setMinInv(50);
            part1.setMaxInv(100);
            outsourcedPartRepository.save(part1);

            OutsourcedPart part2 = new OutsourcedPart();
            part2.setCompanyName("Sunny Sneakers Co.");
            part2.setName("Shoe Cleaner");
            part2.setInv(50);
            part2.setPrice(12.0);
            part2.setMinInv(50);
            part2.setMaxInv(100);
            outsourcedPartRepository.save(part2);

            OutsourcedPart part3 = new OutsourcedPart();
            part3.setCompanyName("Sunny Sneakers Co.");
            part3.setName("Shoe Inserts");
            part3.setInv(30);
            part3.setPrice(8.0);
            part3.setMinInv(50);
            part3.setMaxInv(100);
            outsourcedPartRepository.save(part3);

            OutsourcedPart part4 = new OutsourcedPart();
            part4.setCompanyName("Sunny Sneakers Co.");
            part4.setName("Shoe Grip Pads");
            part4.setInv(20);
            part4.setPrice(7.0);
            part4.setMinInv(50);
            part4.setMaxInv(100);
            outsourcedPartRepository.save(part4);

            OutsourcedPart part5 = new OutsourcedPart();
            part5.setCompanyName("Sunny Sneakers Co.");
            part5.setName("Shoe Polish");
            part5.setInv(40);
            part5.setPrice(6.0);
            part5.setMinInv(50);
            part5.setMaxInv(100);
            outsourcedPartRepository.save(part5);

            // Adding sample products
            Product product1 = new Product();
            product1.setName("Air Sun Max");
            product1.setInv(20);
            product1.setPrice(120.0);
            productRepository.save(product1);

            Product product2 = new Product();
            product2.setName("Yeezy Boost");
            product2.setInv(10);
            product2.setPrice(220.0);
            productRepository.save(product2);

            Product product3 = new Product();
            product3.setName("Nike Air Jordan");
            product3.setInv(15);
            product3.setPrice(150.0);
            productRepository.save(product3);

            Product product4 = new Product();
            product4.setName("Adidas Superstar");
            product4.setInv(25);
            product4.setPrice(100.0);
            productRepository.save(product4);

            Product product5 = new Product();
            product5.setName("Converse Chuck Taylor");
            product5.setInv(30);
            product5.setPrice(60.0);
            productRepository.save(product5);

            System.out.println("Sample inventory added to the database.");
        }

        // Displaying existing parts and products
        List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for (OutsourcedPart part : outsourcedParts) {
            System.out.println(part.getName() + " " + part.getCompanyName());
        }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products: " + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts: " + partRepository.count());
        System.out.println(partRepository.findAll());
    }
}