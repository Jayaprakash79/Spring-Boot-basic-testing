package com.telusko.Spring_Boot_basic.controller;

import com.telusko.Spring_Boot_basic.model.Product;
import com.telusko.Spring_Boot_basic.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.PrivateKey;
import java.util.List;

@RestController
public class ProductController {

    //field injection
//    @Autowired
//    private ProductService productService;

    private ProductService productService;

//    //constrcutor injection
//    public ProductController(ProductService productService) {
//        this.productService = productService;
//    }


//setter injection
    @Autowired
    public void setProductService(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> getProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/product/{prodId}")
    public Product getProduct(@PathVariable int prodId){
        return productService.getProductById(prodId);
    }

    @PutMapping("/update")
    public void updateProduct(@RequestBody Product product){
        productService.updateProduct(product);
    }

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }

    @DeleteMapping("/delete/{prodId}")
    public void deleteProduct(@PathVariable int prodId){
        productService.deleteProductById(prodId);
    }

}
