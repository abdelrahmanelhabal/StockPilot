package com.example.store.controller;

import com.example.store.dto.CategoryRequest;
import com.example.store.dto.CategoryResponse;
import com.example.store.dto.ProductResponse;
import com.example.store.service.CategoryService;
import com.example.store.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService service ;
    private final ProductService productService ;

    public CategoryController(CategoryService service , ProductService productService){
        this.service = service ;
        this.productService = productService ;
    }

    @GetMapping
    public List<CategoryResponse> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public CategoryResponse findById(@PathVariable Long id){
        return service.findById(id);
    }

    @GetMapping("/{id}/products")
    public List<ProductResponse> findProducts(@PathVariable Long id){
        return productService.findByCategory(id);
    }

    @PostMapping
    public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CategoryRequest request){
        CategoryResponse response = service.save(request);
        return ResponseEntity.created(URI.create("/api/categories/" + response.id()))
                .body(response);
    }

    @PutMapping("/{id}")
    public CategoryResponse update(@PathVariable Long id , @Valid @RequestBody CategoryRequest request){
        return service.update(id,request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
