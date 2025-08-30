package com.ecommerce.product.service;

import com.ecommerce.product.dto.ProductRequest;
import com.ecommerce.product.dto.ProductResponse;

import java.util.List;

public interface ProductService {



    ProductResponse createProduct(ProductRequest request, String sellerEmail);

    List<ProductResponse> getAllProduct();

    List<ProductResponse> getMyProducts(String sellerEmail);

    ProductResponse getProductById(Long id);

    ProductResponse updateProduct(Long id, ProductRequest request, String sellerEmail);

    void deleteProduct(Long id, String sellerEmail);




}
