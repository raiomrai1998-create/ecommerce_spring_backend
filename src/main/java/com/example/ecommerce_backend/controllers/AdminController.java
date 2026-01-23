package com.example.ecommerce_backend.controllers;

import com.example.ecommerce_backend.models.Admin;
import com.example.ecommerce_backend.repositries.AdminRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200") // Angular ka URL
public class AdminController {

     AdminRepository adminRepository;
     public AdminController(AdminRepository adminRepository){
         this.adminRepository=adminRepository;
     }
     @PostMapping("/admin")
    public ResponseEntity<?> login(@RequestBody Admin data){
         Admin result=adminRepository.findByUsernameAndPassword(data.getUsername(), data.getPassword());
         if(result!=null){
             return ResponseEntity.ok(Map.of(
                     "status","success",
                     "message","login Success",
                     "data",result

             ));

         }else {
             return ResponseEntity.ok(Map.of(
                     "status","error",
                     "message","User name and password is incorrect"
             ));

         }
     }
}
