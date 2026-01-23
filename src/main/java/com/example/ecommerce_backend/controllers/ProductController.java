package com.example.ecommerce_backend.controllers;

import com.example.ecommerce_backend.models.Products;
import com.example.ecommerce_backend.repositries.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProductController {
    ProductRepository productRepository;
    public ProductController(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    // add new Product
    @PostMapping("/product")
    public Products createProduct(@RequestParam ("category") String category,
                                  @RequestParam ("name") String name,
                                  @RequestParam ("mrp") String mrp,
                                  @RequestParam ("saleprice") String saleprice,
                                  @RequestParam ("description") String description,
                                  @RequestParam ("image1")MultipartFile image1,
                                  @RequestParam ("image2") MultipartFile image2
    )throws IOException {

        // upload first image
        String foldername="upload/";
        String filename1=System.currentTimeMillis()+" "+image1.getOriginalFilename();
        Path path1= Paths.get(foldername,filename1);
        Files.write(path1,image1.getBytes());

        // second upload Image
        String filename2=System.currentTimeMillis()+" "+image2.getOriginalFilename();
        Path path2= Paths.get(foldername,filename2);
        Files.write(path2,image2.getBytes());

        //create models object
        Products data=new Products();
        data.setCategory(category);
        data.setName(name);
        data.setMrp(mrp);
        data.setSaleprice(saleprice);
        data.setDescription(description);
        data.setImage1(filename1);
        data.setImage2(filename2);

        return productRepository.save(data);
    }
    @GetMapping("/product")
    public List<Products> getAll(){
        return productRepository.findAll();
    }

    @GetMapping("/product/{id}")
    public Products getSingle(@PathVariable Long id){
        return productRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        productRepository.deleteById(id);
        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "product Delete Successful"
        ));
    }
}
