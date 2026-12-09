package com.minierp.api_server.service;

import com.minierp.api_server.dto.product.ProductDto;
import com.minierp.api_server.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductMapper productMapper;

    @Autowired
    public ProductService(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    @Transactional
    public void add(ProductDto dto) {

        // 상품이름 조회 후, 같은 이름의 상품이 있다면 throw
        if(productMapper.findByName(dto.getName()).isPresent()){
            throw new IllegalArgumentException("이미 존재하는 상품입니다.");
        }

        productMapper.insert(dto);
    }

    public Optional<ProductDto> findById(Long id) {
        return productMapper.findById(id);
    }

    public Optional<ProductDto> findByName(String name) {
        return productMapper.findByName(name);
    }

    public List<ProductDto> findAll() {
        return productMapper.findAll();
    }

    @Transactional
    public int update(Long productId, ProductDto request) {

        ProductDto dto = new  ProductDto();

        dto.setId(productId);
        dto.setName(request.getName());
        dto.setPrice(request.getPrice());

        return productMapper.update(dto);
    }

    @Transactional
    public void increaseStock(Long productId, int quantity) {

        if(quantity <= 0){
            throw new IllegalArgumentException("재고 입고 수량이 0보다 커야합니다.");
        }

       int result = productMapper.increaseStock(productId, quantity);

        if (result == 0) {
            throw new IllegalStateException(
                    "상품이 존재하지 않거나 재고가 부족합니다.");
        }
    }

    @Transactional
    public void decreaseStock(Long productId, int quantity) {

        if(quantity <= 0){
            throw new IllegalArgumentException("재고 입고 수량이 0보다 커야합니다.");
        }

        int result = productMapper.decreaseStock(productId, quantity);

        if (result == 0) {
            throw new IllegalStateException(
                    "상품이 존재하지 않거나 재고가 부족합니다.");
        }
    }

    public List<ProductDto> getLowStock() {
        return productMapper.findByLowStock();
    }
}
