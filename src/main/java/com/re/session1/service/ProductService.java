package com.re.session1.service;


import com.re.session1.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getProducts();
    Product getProductById(Long id);
    Product saveProduct(Product product);
    Boolean deleteProduct(Long id);
    Product updateProduct(Long id, Product product);
}
