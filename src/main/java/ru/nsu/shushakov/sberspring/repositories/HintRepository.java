package ru.nsu.shushakov.sberspring.repositories;

import ru.nsu.shushakov.sberspring.entities.Hint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HintRepository extends JpaRepository<Hint, Long> {
    Optional<Hint> findByBuildId(Long buildId);
}

