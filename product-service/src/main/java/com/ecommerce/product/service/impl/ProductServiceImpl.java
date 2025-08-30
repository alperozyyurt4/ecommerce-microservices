package com.ecommerce.product.service.impl;

import com.ecommerce.product.dto.ProductRequest;
import com.ecommerce.product.dto.ProductResponse;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.service.ProductService;
import com.ecommerce.product.service.mapper.ProductMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponse createProduct(ProductRequest request, String sellerEmail) {
        Product product = ProductMapper.toEntity(request);

        return ProductMapper.toResponse(product);
    }

    @Override
    public List<ProductResponse> getAllProduct() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> getMyProducts(String sellerEmail) {
        return productRepository.findAllBySellerEmail(sellerEmail)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ürün bulunamadı"));
        return ProductMapper.toResponse(product);

    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest request, String sellerEmail) {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Ürün bulunamadı"));
        if (!product.getSellerEmail().equals(sellerEmail)){
            throw new SecurityException("Bu ürünü düzenleme yetkinizs yok");
        }
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());

        Product savedProduct = productRepository.save(product);

        return ProductMapper.toResponse(savedProduct);
    }

    @Override
    public void deleteProduct(Long id, String sellerEmail) {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Ürün bulunamadı"));

        if (!product.getSellerEmail().equals(sellerEmail)){
            throw new SecurityException("Bu ürünü silme yetkiniz bulunmamaktadır");
        }
        productRepository.delete(product);
    }
}
