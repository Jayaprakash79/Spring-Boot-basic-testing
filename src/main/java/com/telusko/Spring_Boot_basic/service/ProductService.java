package com.telusko.Spring_Boot_basic.service;

import com.telusko.Spring_Boot_basic.model.Product;
import com.telusko.Spring_Boot_basic.repository.ProductRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

//    List<Product> products = new ArrayList<>(Arrays.asList(new Product(101, "IPhone",700000),
//                                            new Product(102, "Iqoo",360000),
//                                            new Product(103, "Samsung",60000)));
    @Autowired
    private ProductRespository productRespository;

    public List<Product> getAllProducts(){
        return productRespository.findAll();
    }


    public Product getProductById(int prodId) {

//        return products.stream().filter(p -> p.getProdId() == prodId).findFirst()
//                .orElse(new Product(100,"No item",0));
        return productRespository.findById(prodId).orElse(new Product());
    }
    public void updateProduct(Product product){
//        int index = 0;
//        for(int i=0; i<products.size(); i++){
//            if(products.get(i) == product){
//                index = i;
//            }
//        }
//        products.set(index, product);
        productRespository.save(product);
    }

    public Product addProduct(Product product) {
        boolean validation = validateProductName(product.getProdName());
        if(validation){
            return productRespository.save(product);
        }
        else{
            throw new RuntimeException("Invalid name of product");
        }

    }

    private boolean validateProductName(String name){
        return name != null && !name.isEmpty();
    }



    public void deleteProductById(int prodId) {
//        int index = 0;
//        for(int i=0; i < products.size(); i++){
//            if(products.get(i).getProdId() == prodId){
//                index = i;
//                break;
//            }
//        }
//        products.remove(index);
        productRespository.deleteById(prodId);
    }
}
