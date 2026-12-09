package com.minierp.api_server.mapper;

import com.minierp.api_server.dto.product.ProductDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface ProductMapper {

    void insert(ProductDto dto);
    Optional<ProductDto> findByName(String name);
    List<ProductDto> findAll();
    Optional<ProductDto> findById(Long id);
    int update(ProductDto dto);

    // 재고 증가
    int increaseStock(@Param("id") Long productId, @Param("quantity") int quantity);

    // 재고 감소
    int decreaseStock(@Param("id") Long productId, @Param("quantity") int quantity);

    List<ProductDto> findByLowStock();
}
