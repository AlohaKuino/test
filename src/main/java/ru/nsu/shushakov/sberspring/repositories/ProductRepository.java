package ru.nsu.shushakov.sberspring.repositories;

import ru.nsu.shushakov.sberspring.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByName(String name);
}

