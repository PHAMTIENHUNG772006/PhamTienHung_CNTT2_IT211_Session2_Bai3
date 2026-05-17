package com.re.session1.controller;

import com.re.session1.model.dto.response.ApiDataResponse;
import com.re.session1.model.entity.Product;
import com.re.session1.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;


    @GetMapping(value = "/{id}", produces = {"application/json", "application/xml"})
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        return productService.getProducts().stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .map(p -> ResponseEntity.ok(new ApiDataResponse<>(true, "Thành công", p, HttpStatus.OK)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiDataResponse<>(false, "Không tìm thấy sản phẩm", null, HttpStatus.NOT_FOUND)));
    }


    @PostMapping(produces = {"application/json", "application/xml"})
    public ResponseEntity<ApiDataResponse<Product>> createProduct(@RequestBody Product product) {

        Product savedProduct = productService.saveProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiDataResponse<>(true, "Tạo mới thành công", savedProduct, HttpStatus.CREATED));
    }


    @PutMapping(value = "/{id}", produces = {"application/json", "application/xml"})
    public ResponseEntity<ApiDataResponse<Product>> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product updated = productService.updateProduct(id, product);
        if (updated != null) {
            return ResponseEntity.ok(new ApiDataResponse<>(true, "Cập nhật thành công", updated, HttpStatus.OK));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiDataResponse<>(false, "Không tìm thấy để cập nhật", null, HttpStatus.NOT_FOUND));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiDataResponse<>(false, "Không tìm thấy để xóa", null, HttpStatus.NOT_FOUND));
    }
}
