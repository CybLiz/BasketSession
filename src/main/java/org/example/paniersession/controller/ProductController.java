package org.example.paniersession.controller;

import org.example.paniersession.entite.Product;
import org.example.paniersession.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/basket")
public class ProductController {

    private ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public void addProduct(@RequestBody Product product) {
        productService.addProduct(product);
    }

    @GetMapping("/products")
    public Map<Integer, Product> getProducts() {
        return productService.getProducts();
    }

    @DeleteMapping
    public void deleteProduct(@RequestBody Product product) {
        productService.deleteProduct(product);

    }

    @GetMapping("/total")
    public int getTotal() {
        return productService.total();
    }


}
