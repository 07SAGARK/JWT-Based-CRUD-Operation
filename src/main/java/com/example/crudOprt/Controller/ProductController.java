package com.example.crudOprt.Controller;

import com.example.crudOprt.Entity.Product;
import com.example.crudOprt.Service.ProductService;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {
    @Autowired
    private ProductService service;

    @PostMapping("/product/add")
    public Object postProduct(@RequestBody Product product){
        return service.postProduct(product);
    }
    @GetMapping("/product/get")
    public Object getProduct(){
        return service.getProduct();
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<Object> updateProduct(@PathVariable int id, @RequestBody Product product){
        return service.updateProduct(id,product);
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<Object> deleteProduct(@PathVariable Integer id){
        return service.deleteProduct(id);
    }
    @GetMapping("/product/vendor")
    public ResponseEntity<Object> getProductByVendor(@RequestParam String value){
        return service.getProductByVendor(value);
    }

}
