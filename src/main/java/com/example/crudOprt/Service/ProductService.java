package com.example.crudOprt.Service;

import com.example.crudOprt.Entity.Product;
import com.example.crudOprt.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public Object postProduct(Product product){
        if (product==null){
            return ResponseEntity.badRequest().build();
        }
        repository.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    public Object getProduct(){
        List<Product> products=repository.findAll();
        if (products.isEmpty()){
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(products);
    }
    public ResponseEntity<Object> updateProduct(int id, Product product){
        Optional<Product> product1=repository.findById(id);
        if (product1.isEmpty()){
            return ResponseEntity.badRequest().build();
        }
        Product result=product1.get();
        result.setStock(product.getStock());
        result.setPrice(product.getPrice());
        repository.save(result);
        return ResponseEntity.ok().build();
    }
    public ResponseEntity<Object> deleteProduct(int id){
        Optional<Product> product=repository.findById(id);
        if (product.isEmpty()){
            return ResponseEntity.badRequest().build();
        }
        repository.deleteById(id);
        return ResponseEntity.ok().build();
    }
    public ResponseEntity<Object> getProductByVendor(String value){
        Optional<Product> product=repository.findByVendor(value);
        if(product.isEmpty()){
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(product);
    }
}
