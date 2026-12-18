package com.example.store.service;

import com.example.store.dto.ProductRequest;
import com.example.store.dto.ProductResponse;
import com.example.store.exception.DuplicateNameException;
import com.example.store.exception.NotFoundException;
import com.example.store.model.Category;
import com.example.store.model.Product;
import com.example.store.model.Supplier;
import com.example.store.repository.CategoryRepository;
import com.example.store.repository.ProductRepository;
import com.example.store.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository ;
    private final CategoryRepository categoryRepository ;
    private final SupplierRepository supplierRepository ;

    public ProductService(ProductRepository repository , CategoryRepository categoryRepository , SupplierRepository supplierRepository){
        this.repository = repository ;
        this.categoryRepository = categoryRepository ;
        this.supplierRepository = supplierRepository ;
    }


    @Transactional(readOnly = true)
    public List<ProductResponse> findAll(){
        return toResponses(repository.findAll());
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id){
        return toResponse(getProduct(id));
    }

    @Transactional
    public ProductResponse save(ProductRequest request){
        if(repository.existsByNameIgnoreCase(request.name())){
            throw new DuplicateNameException("A product named '" + request.name() + "' already exists") ;
        }
        Category category = getCategory(request.categoryId());
        Supplier supplier = getSupplier(request.supplierId());
        Product product = new Product(request.name() , request.price() , request.stock() , category , supplier);
        return toResponse(repository.save(product));
    }

    @Transactional
    public ProductResponse update(Long id , ProductRequest request){
        Product product = getProduct(id);
        if (repository.existsByNameIgnoreCaseAndIdNot(request.name(), id)) {
            throw new DuplicateNameException("A product named '" + request.name() + "' already exists");
        }
        Category category = getCategory(request.categoryId());
        Supplier supplier = getSupplier(request.supplierId());
        product.setName(request.name());
        product.setPrice(request.price());
        product.setStock(request.stock());
        product.setCategory(category);
        product.setSupplier(supplier);
        return toResponse(repository.save(product));
    }

    @Transactional
    public void delete(long id){
        if(!repository.existsById(id)){
            throw new NotFoundException("product with id " + id + " not found");
        }
        repository.deleteById(id);
    }

    private Product getProduct(Long id) {
        Optional<Product> product = repository.findById(id);
        if (product.isEmpty()) {
            throw new NotFoundException("product with id " + id + " not found");
        }
        return product.get();
    }


    private Category getCategory(Long id){
        Optional<Category> category = categoryRepository.findById(id);
        if(category.isEmpty()){
            throw new NotFoundException("category with id " + id + " not found");
        }
        return category.get();
    }

    private Supplier getSupplier(Long id){
        Optional<Supplier> supplier = supplierRepository.findById(id);
        if(supplier.isEmpty()){
            throw new NotFoundException("supplier with id " + id + " not found");
        }
        return supplier.get();
    }

    private List<ProductResponse> toResponses(List<Product> products) {
        List<ProductResponse> result = new ArrayList<>();
        for (Product product : products) {
            result.add(toResponse(product));
        }
        return result;
    }

    private ProductResponse toResponse(Product product){
        return new ProductResponse(product.getId() , product.getName() , product.getPrice()
                    , product.getStock() , product.getCategory().getId() , product.getCategory().getName() , product.getSupplier().getId() ,product.getSupplier().getName());
    }
}
