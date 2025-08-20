package org.example.paniersession.service;


import jakarta.servlet.http.HttpSession;
import org.example.paniersession.entite.Product;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ProductService {
    private HttpSession session;
    private int cpt = 1;

    public ProductService(HttpSession session) {
        this.session = session;
    }

    //Add product to basket
    public void addProduct(Product product) {
        Map<Integer, Product> map = (Map<Integer, Product>) session.getAttribute("MyProduct");
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(cpt++, product);
        session.setAttribute("MyProduct", map);
    }

    //Get all basket products
    public Map<Integer, Product> getProducts() {
        return (Map<Integer, Product>) session.getAttribute("MyProduct");
    }

    //Delete a product from basket
    public Map<Integer, Product> deleteProduct(int productId) {
        Map<Integer, Product> map = (Map<Integer, Product>) session.getAttribute("MyProduct");
        if (map != null) {
            map.entrySet().removeIf(entry -> entry.getValue().getId() == productId);
            session.setAttribute("MyProduct", map);
        }
        return map;
    }

    //Validate basket and get total
    public int total() {
        Map<Integer, Product> map = (Map<Integer, Product>) session.getAttribute("MyProduct");
        if (map == null || map.isEmpty()) {
            return 0;
        }

        return map.values().stream()
                .mapToInt(Product::getPrice)
                .sum();


    }
}
