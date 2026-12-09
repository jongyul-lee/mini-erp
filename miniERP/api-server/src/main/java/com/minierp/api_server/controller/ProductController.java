package com.minierp.api_server.controller;

import com.minierp.api_server.dto.product.ProductDto;
import com.minierp.api_server.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/product")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService){
        this.productService =  productService;
    }

    /* 상품 등록 */
    @PostMapping
    public ResponseEntity<Void> add(@RequestBody ProductDto request){
        productService.add(request);

        return ResponseEntity.status(201).build();
    }

    /* 상품 이름으로 조회 */
    @GetMapping("/name/{name}")
    public ResponseEntity<ProductDto> getByName(@PathVariable String name){
        var result = productService.findByName(name)
                .orElseThrow(()-> new IllegalArgumentException("Product not found"));

        return ResponseEntity.ok().body(result);
    }

    /* 상품 ID로 조회*/
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDto> getById(@PathVariable Long productId){
        var result = productService.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        return ResponseEntity.ok().body(result);
    }

    /* 모든 상품 조회 */
    @GetMapping("/all")
    public ResponseEntity<List<ProductDto>> getAll(){
        var result = productService.findAll();

        return  ResponseEntity.ok(result);
    }

    /* 상품 정보 업데이트 */
    @PutMapping("/{productId}")
    public ResponseEntity<Integer> update(@PathVariable Long productId, @RequestBody ProductDto request){
        var result = productService.update(productId, request);

        return ResponseEntity.ok().body(result);
    }

    @PostMapping("/{productId}/stock/increase")
    public ResponseEntity<Integer> increaseQuantity(@PathVariable Long productId, @RequestParam int quantity){

        productService.increaseStock(productId, quantity);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{productId}/stock/decrease")
    public ResponseEntity<Integer> decreaseQuantity(@PathVariable Long productId, @RequestParam int quantity){

        productService.decreaseStock(productId, quantity);

        return ResponseEntity.ok().build();
    }


    @GetMapping("/low-stock")
    public ResponseEntity<List<ProductDto>> getLowStock(){
        var result = productService.getLowStock();

        return ResponseEntity.ok().body(result);
    }
}
