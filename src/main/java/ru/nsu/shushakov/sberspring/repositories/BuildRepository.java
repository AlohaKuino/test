package ru.nsu.shushakov.sberspring.repositories;

import ru.nsu.shushakov.sberspring.entities.Build;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BuildRepository extends JpaRepository<Build, Long> {
    List<Build> findByProductId(Long productId);
}

