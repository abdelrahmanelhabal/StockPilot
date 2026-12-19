package com.example.store.controller;

import com.example.store.dto.ProductRequest;
import com.example.store.dto.ProductResponse;
import com.example.store.dto.QuantityRequest;
import com.example.store.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service ;

    public ProductController(ProductService service){
        this.service = service;
    }

    @GetMapping
    public List<ProductResponse> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ProductResponse findById(@PathVariable Long id){
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request){
        ProductResponse response = service.save(request);
        return ResponseEntity
                .created(URI.create("/api/products/" + response.id()))
                .body(response);
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id , @Valid @RequestBody ProductRequest request){
        return service.update(id,request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

    @PostMapping("/{id}/sell")
    public ProductResponse sell(@PathVariable Long id , @Valid @RequestBody QuantityRequest request){
        return service.sell(id,request);
    }

    @PostMapping("/{id}/restock")
    public ProductResponse restock(@PathVariable Long id , @Valid @RequestBody QuantityRequest request){
        return service.restock(id,request);
    }
}
