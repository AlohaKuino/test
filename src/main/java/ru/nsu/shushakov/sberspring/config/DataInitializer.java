package ru.nsu.shushakov.sberspring.config;

import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.nsu.shushakov.sberspring.entities.Build;
import ru.nsu.shushakov.sberspring.entities.Hint;
import ru.nsu.shushakov.sberspring.entities.Product;
import ru.nsu.shushakov.sberspring.repositories.BuildRepository;
import ru.nsu.shushakov.sberspring.repositories.HintRepository;
import ru.nsu.shushakov.sberspring.repositories.ProductRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepo;
    private final BuildRepository buildRepo;
    private final HintRepository hintRepo;

    public DataInitializer(ProductRepository productRepo, BuildRepository buildRepo, HintRepository hintRepo) {
        this.productRepo = productRepo;
        this.buildRepo = buildRepo;
        this.hintRepo = hintRepo;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (productRepo.count() == 0) {
            //Продукты
            Product java = productRepo.save(new Product("Java"));
            Product gcc = productRepo.save(new Product("GCC"));
            Product llvm = productRepo.save(new Product("LLVM"));

            //Билды
            Build jdk8 = buildRepo.save(new Build("JDK 8", java));
            Build jdk11 = buildRepo.save(new Build("JDK 11", java));
            Build jdk21 = buildRepo.save(new Build("JDK 21", java));

            Build gcc93 = buildRepo.save(new Build("GCC 9.3", gcc));
            Build gcc112 = buildRepo.save(new Build("GCC 11.2", gcc));

            Build llvm12 = buildRepo.save(new Build("LLVM 12", llvm));
            Build llvm17 = buildRepo.save(new Build("LLVM 17", llvm));

            //Хинты
            hintRepo.save(new Hint("Старый LTS", jdk8));
            hintRepo.save(new Hint("Современный LTS", jdk11));
            hintRepo.save(new Hint("С поддержкой C++20", gcc112));
            hintRepo.save(new Hint("Новая оптимизация", llvm17));
        }
    }
}
