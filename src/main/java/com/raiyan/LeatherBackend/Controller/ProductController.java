package com.raiyan.LeatherBackend.Controller;

import com.raiyan.LeatherBackend.Entity.Products;
import com.raiyan.LeatherBackend.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Products> getAllProducts(){
        return productService.getProducts();
    }

    @PostMapping("/add")
    public String addAProduct(@RequestBody Products product){
        productService.addProduct(product);

        return "Product added successfully!";
    }

    @GetMapping("/{id}")
    public Products getAProduct(@PathVariable Long id){
        return productService.getSpecificProduct(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteAProduct(@PathVariable Long id){

        productService.deleteTheProduct(id);
        return "Product deleted successfully!";
    }
}
