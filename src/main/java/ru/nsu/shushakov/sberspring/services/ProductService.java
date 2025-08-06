package ru.nsu.shushakov.sberspring.services;

import org.springframework.stereotype.Service;
import ru.nsu.shushakov.sberspring.entities.Product;
import ru.nsu.shushakov.sberspring.entities.Build;
import ru.nsu.shushakov.sberspring.repositories.ProductRepository;
import ru.nsu.shushakov.sberspring.repositories.BuildRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProductService {

    private final ProductRepository productRepo;
    private final BuildRepository buildRepo;

    public ProductService(ProductRepository productRepo, BuildRepository buildRepo) {
        this.productRepo = productRepo;
        this.buildRepo = buildRepo;
    }

    public List<Product> findAllProducts() {
        return productRepo.findAll();
    }

    public Product getProductById(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id " + id));
    }

    public List<Build> getBuildsForProduct(Long productId) {
        return buildRepo.findByProductId(productId);
    }
}
