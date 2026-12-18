package com.example.store.service;

import com.example.store.dto.CategoryRequest;
import com.example.store.dto.CategoryResponse;
import com.example.store.exception.NotFoundException;
import com.example.store.exception.DuplicateNameException;
import com.example.store.exception.ResourceInUseException;
import com.example.store.model.Category;
import com.example.store.model.Product;
import com.example.store.repository.CategoryRepository;
import com.example.store.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository repository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository repository , ProductRepository productRepository){
        this.repository = repository ;
        this.productRepository = productRepository ;
    }

    public List<CategoryResponse> findAll(){
        return toResponses(repository.findAll());
    }

    public CategoryResponse findById(long id){
        return toResponse(getCategory(id));
    }

    public CategoryResponse save(CategoryRequest request){
        if(repository.existsByNameIgnoreCase(request.name())){
            throw new DuplicateNameException("A category named '" + request.name() + "' already exists");
        }
        Category category = new Category(request.name());
        return toResponse(repository.save(category));
    }

    public CategoryResponse update(Long id , CategoryRequest request){
        Category category = getCategory(id);
        if(!category.getName().equalsIgnoreCase(request.name()) && repository.existsByNameIgnoreCase(request.name())){
            throw new DuplicateNameException("A category named '" + request.name() + "' already exists");
        }
        category.setName(request.name());
        return toResponse(repository.save(category));
    }

    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new NotFoundException("Category with id " + id + " not found");
        }
        if(productRepository.existsByCategoryId(id)){
            throw new ResourceInUseException("cannot delete Category with " + id + " because products still belong to it") ;
        }
        repository.deleteById(id);
    }

    private Category getCategory(long id){
        Optional<Category> category = repository.findById(id);
        if(category.isEmpty()){
            throw new NotFoundException("Category with id " + id + " not found") ;
        }
        return category.get();
    }

    private List<CategoryResponse> toResponses(List<Category> Categories) {
        List<CategoryResponse> result = new ArrayList<>() ;
        for(Category category : Categories){
            result.add(toResponse(category));
        }
        return result ;
    }

    private CategoryResponse toResponse(Category category){
        List<Product> products = productRepository.findByCategoryId(category.getId());
        long stockValue = 0 ;
        for(Product product : products){
            stockValue += product.getPrice() * product.getStock() ;
        }
        return new CategoryResponse(category.getId() , category.getName() , products.size() , stockValue);
    }
}
