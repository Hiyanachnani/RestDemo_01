package com.hsbc.controller;

import com.hsbc.entity.Product;
import com.hsbc.exception.InvalidIdException;
import com.hsbc.service.ProductService;
import org.apache.catalina.LifecycleState;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// all requests submitted with "/student" endpoint should be handled by this class

@RestController
@RequestMapping("/products")
@CrossOrigin(origins ="*")
public class ProductController {
    ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> findAllProducts() throws InvalidIdException {
        List<Product> products = productService.findAllProduct();
        return products;
    }

    @PostMapping
    public Product saveProduct(@RequestBody Product product){
        System.out.println("product saved");
        return productService.saveProduct(product);
//        return "product saved";
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Integer id, @RequestBody Product product) throws InvalidIdException {
        if (product.getId() != id){
            product.setId(id);
        }
        Product updated = productService.updateProduct(product);
        System.out.println("product updated");
        return updated ;
//        return productService.saveProduct(product);
//        return "product saved";
    }







    /*
    findAll
    findById
    save
    update
    delete
     */

    // Add this method to `src/main/java/com/hsbc/controller/ProductController.java`
//    @GetMapping("/{id}")
//    public Product findProductById(@PathVariable("id") int id) throws InvalidIdException {
//        Product product = productService.findProductById(id);
//        if (product == null) {
//            throw new InvalidIdException("Product not found for id: " + id);
//        }
//        return product;
//    }

// Add these imports at the top of `src/main/java/com/hsbc/controller/ProductController.java`



//    public ResponseEntity<List<Product>> findAllProducts() {
//        List<Product> products = productService.findAllProduct();
////        if (product == null) {
////            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
////        }
//        return ResponseEntity.ok(products);
//    }



    @GetMapping("/{id}")
    public ResponseEntity<Product> findProductById(@PathVariable("id") int id) {
        Product product = productService.findProductById(id);
        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(product);
    }
}