package com.example.store.service;

import com.example.store.dto.SupplierRequest;
import com.example.store.dto.SupplierResponse;
import com.example.store.exception.DuplicateNameException;
import com.example.store.exception.NotFoundException;
import com.example.store.exception.ResourceInUseException;
import com.example.store.model.Supplier;
import com.example.store.repository.ProductRepository;
import com.example.store.repository.SupplierRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {
    private final SupplierRepository repository ;
    private final ProductRepository productRepository ;

    public SupplierService(SupplierRepository repository , ProductRepository productRepository){
        this.repository = repository ;
        this.productRepository = productRepository ;
    }

    @Transactional(readOnly = true)
    public List<SupplierResponse> findAll(){
        return toResponses(repository.findAll());
    }

    @Transactional(readOnly = true)
    public SupplierResponse findById(Long id){
        return toResponse(getSupplier(id));
    }

    @Transactional
    public SupplierResponse save(SupplierRequest request){
        if(repository.existsByNameIgnoreCase(request.name())){
            throw new DuplicateNameException("A supplier named '" + request.name() + "' already exists");
        }
        Supplier supplier = new Supplier(request.name() , request.phone() , request.city());
        return toResponse(repository.save(supplier));
    }

    @Transactional
    public SupplierResponse update(Long id , SupplierRequest request){
        Supplier supplier = getSupplier(id);
        if(!supplier.getName().equalsIgnoreCase(request.name()) && repository.existsByNameIgnoreCase(request.name())){
            throw new DuplicateNameException("A supplier named '" + request.name() + "' already exists");
        }
        supplier.setCity(request.city());
        supplier.setName(request.name());
        supplier.setPhone(request.phone());
        return toResponse(repository.save(supplier));
    }

    @Transactional
    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new NotFoundException("Supplier with id " + id + " not found");
        }
        if(productRepository.existsBySupplierId(id)){
            throw new ResourceInUseException("cannot delete Supplier with " + id + " because products still belong to it") ;
        }
        repository.deleteById(id);
    }

    private Supplier getSupplier(Long id){
        Optional<Supplier> supplier = repository.findById(id);
        if(supplier.isEmpty()){
            throw new NotFoundException("Supplier with id " + id + " not found");
        }
        return supplier.get();
    }

    private List<SupplierResponse> toResponses(List<Supplier> suppliers) {
        List<SupplierResponse> result = new ArrayList<>() ;
        for(Supplier supplier : suppliers){
            result.add(toResponse(supplier));
        }
        return result ;
    }

    private SupplierResponse toResponse(Supplier supplier){
        return new SupplierResponse(supplier.getId() , supplier.getName() , supplier.getPhone() , supplier.getCity());
    }
}
