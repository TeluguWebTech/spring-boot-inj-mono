package com.kalyan.excelingestion.service;

import com.kalyan.excelingestion.model.Product;
import org.springframework.stereotype.Service;

@Service
public class ValidationService {

    public void validateProduct(Product product){

        System.out.println("Validating product: " + product.getName() + " price=" + product.getPrice());

        if(product.getName() == null || product.getName().isBlank()){
            throw new RuntimeException("Product name is missing");
        }

        if(product.getPrice() <= 0){
            throw new RuntimeException(
                    "Invalid price for product: " + product.getName()
            );
        }

        if(product.getDescription() == null || product.getDescription().isBlank()){
            throw new RuntimeException("Description missing for product: " + product.getName());
        }
    }
}