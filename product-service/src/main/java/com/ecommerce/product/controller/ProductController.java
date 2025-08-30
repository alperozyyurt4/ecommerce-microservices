package com.ecommerce.product.controller;

import com.ecommerce.product.dto.ProductRequest;
import com.ecommerce.product.dto.ProductResponse;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

        private final ProductService productService;

        @PostMapping
        @PreAuthorize("hasRole('SELLER')")
        public ResponseEntity<ProductResponse> createProduct(
                @RequestBody ProductRequest request, @AuthenticationPrincipal Product seller){

                return ResponseEntity.ok(productService.createProduct(request, seller.getSellerEmail()));
        }

        @GetMapping
        @PreAuthorize("hasAnyRole('ADMIN', 'SELLER', 'USER')")
        public ResponseEntity<List<ProductResponse>> getAll(){
                return ResponseEntity.ok(productService.getAllProduct());
        }

        @GetMapping("/my")
        @PreAuthorize("hasRole('SELLER')")
        public ResponseEntity<List<ProductResponse>> getMyProducts(@AuthenticationPrincipal Product seller){
                return ResponseEntity.ok(productService.getMyProducts(seller.getSellerEmail()));
        }

        @GetMapping("/{id}")
        @PreAuthorize("hasAnyRole('ADMIN', 'SELLER', 'USER')")
        public ResponseEntity<ProductResponse> getById(@PathVariable Long id){
                return ResponseEntity.ok(productService.getProductById(id));
        }

        @PutMapping("/{id}")
        @PreAuthorize("hasRole('SELLER')")
        public ResponseEntity<ProductResponse> update(
                @PathVariable Long id, @RequestBody ProductRequest request, @AuthenticationPrincipal Product seller){
                return ResponseEntity.ok(productService.updateProduct(id, request, seller.getSellerEmail()));
        }


        @DeleteMapping("/{id}")
        @PreAuthorize("hasRole('SELLER')")
        public ResponseEntity<Void> delete(@PathVariable Long id,
                                           @AuthenticationPrincipal Product seller) {
                productService.deleteProduct(id, seller.getSellerEmail());
                return ResponseEntity.noContent().build();
        }



}
