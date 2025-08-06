package ru.nsu.shushakov.sberspring.services;

import org.springframework.stereotype.Service;
import ru.nsu.shushakov.sberspring.entities.Build;
import ru.nsu.shushakov.sberspring.entities.Hint;
import ru.nsu.shushakov.sberspring.repositories.BuildRepository;
import ru.nsu.shushakov.sberspring.repositories.HintRepository;

import java.util.NoSuchElementException;

@Service
public class HintService {

    private final HintRepository hintRepo;
    private final BuildRepository buildRepo;

    public HintService(HintRepository hintRepo, BuildRepository buildRepo) {
        this.hintRepo = hintRepo;
        this.buildRepo = buildRepo;
    }

    public Hint prepareNewHint(Long buildId) {
        Build build = buildRepo.findById(buildId)
                .orElseThrow(() -> new NoSuchElementException("Build not found with id " + buildId));
        Hint hint = new Hint();
        hint.setBuild(build);
        return hint;
    }

    public void saveHint(Long buildId, Hint hint) {
        Build build = buildRepo.findById(buildId)
                .orElseThrow(() -> new NoSuchElementException("Build not found with id " + buildId));
        hint.setBuild(build);
        hintRepo.save(hint);
    }

    public Hint getHint(Long hintId) {
        return hintRepo.findById(hintId)
                .orElseThrow(() -> new NoSuchElementException("Hint not found with id " + hintId));
    }

    public void updateHint(Hint updated) {
        Hint existing = getHint(updated.getId());
        existing.setText(updated.getText());
        hintRepo.save(existing);
    }

    public Long deleteHint(Long hintId) {
        Hint hint = getHint(hintId);
        Long productId = hint.getBuild().getProduct().getId();

        Build build = hint.getBuild();
        build.setHint(null);
        buildRepo.save(build);

        hintRepo.delete(hint);
        return productId;
    }
}
