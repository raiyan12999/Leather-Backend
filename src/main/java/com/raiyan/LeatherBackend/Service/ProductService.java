package com.raiyan.LeatherBackend.Service;

import com.raiyan.LeatherBackend.Entity.Products;
import com.raiyan.LeatherBackend.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<Products> getProducts(){
        return productRepo.findAll();
    }

    public void addProduct(Products product){
        productRepo.save(product);
    }

    public Products getSpecificProduct (long id){
        return productRepo.findById(id).orElse(new Products());
    }

    public void deleteTheProduct (long id){
        productRepo.deleteById(id);
    }
}
