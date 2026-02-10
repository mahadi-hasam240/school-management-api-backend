package com.business.tabligbd.shop.service;

import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.shop.domain.dto.response.ProductResponse;
import com.business.tabligbd.shop.domain.entity.Product;
import com.business.tabligbd.shop.mapper.ProductMapper;
import com.business.tabligbd.shop.repository.ProductRepository;
import com.business.tabligbd.shop.repository.ProductSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> search(String q, String category, Pageable pageable) {
        Specification<Product> spec = ProductSpecification.buildSearchSpec(q, category);
        return productRepository.findAll(spec, pageable).map(ProductMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found: " + id));
        return ProductMapper.toResponse(product);
    }
}
