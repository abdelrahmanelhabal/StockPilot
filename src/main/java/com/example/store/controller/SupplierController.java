package com.example.store.controller;

import com.example.store.dto.ProductResponse;
import com.example.store.dto.SupplierRequest;
import com.example.store.dto.SupplierResponse;
import com.example.store.service.ProductService;
import com.example.store.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    private final SupplierService service ;
    private final ProductService productService ;

    public SupplierController(SupplierService service , ProductService productService){
        this.service = service ;
        this.productService = productService ;
    }

    @GetMapping
    public List<SupplierResponse> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public SupplierResponse findById(@PathVariable Long id){
        return service.findById(id);
    }

    @GetMapping("/{id}/products")
    public List<ProductResponse> findProducts(@PathVariable Long id){
        return productService.findBySupplier(id);
    }

    @PostMapping
    public ResponseEntity<SupplierResponse> create(@Valid @RequestBody SupplierRequest request){
        SupplierResponse response = service.save(request);
        return ResponseEntity
                .created(URI.create("/api/suppliers/" + response.id()))
                .body(response);
    }

    @PutMapping("/{id}")
    public SupplierResponse update(@PathVariable Long id , @Valid @RequestBody SupplierRequest request){
        return service.update(id,request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

}
