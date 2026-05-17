package com.re.session1.service;

import com.re.session1.model.entity.Product;
import com.re.session1.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;
    @Override
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Boolean deleteProduct(Long id) {

        productRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm cần xóa"));

        productRepository.deleteById(id);
        return true;
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        productRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm cần cập nhật"));

        product.setId(id);
        return productRepository.save(product);

    }
}
