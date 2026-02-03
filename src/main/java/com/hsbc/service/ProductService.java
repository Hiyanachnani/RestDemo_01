package com.hsbc.service;

import com.hsbc.entity.Product;
import com.hsbc.exception.InvalidIdException;
import com.hsbc.repo.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public Product saveProduct(Product product){
        return productRepo.save(product);
    }
    public Product findProduct(int id) throws InvalidIdException{
        Optional<Product> optProduct = productRepo.findById(id);
        Product product = optProduct.orElseThrow(
                ()->new InvalidIdException("invalid id "+id)
        );

        return product;
    }

    public Product updateProduct(Product product) throws InvalidIdException {
        findProduct(product.getId());
        return productRepo.save(product);
    }
    public Product deleteProduct(int id) throws InvalidIdException{
//        Optional<Product> product = productRepo.findById(id);
        Product product = findProduct(id);
        productRepo.deleteById(id);
        return product;

    }

    // define findAllProduct method
    public List<Product> findAllProduct(){
        return productRepo.findAll();
    }

    public List<Product> findProductByName(String name) throws Exception{
        List<Product> products = productRepo.findByName(name);
        return products;
    }

    public List<Product> findProductByPartialName(String name){
        return productRepo.findByPartialName(name);
    }

    public Product findProductById(int id) {
        Optional<Product> optProduct = productRepo.findById(id);
        return optProduct.orElse(null);
    }
}
