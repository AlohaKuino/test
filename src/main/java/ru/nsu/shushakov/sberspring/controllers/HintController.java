package ru.nsu.shushakov.sberspring.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.nsu.shushakov.sberspring.entities.Hint;
import ru.nsu.shushakov.sberspring.services.HintService;

@Controller
@RequestMapping("/hints")
public class HintController {

    private final HintService hintService;

    public HintController(HintService hintService) {
        this.hintService = hintService;
    }

    @GetMapping("/add/{buildId}")
    public String showAddForm(@PathVariable Long buildId, Model model) {
        model.addAttribute("hint", hintService.prepareNewHint(buildId));
        return "hint_form";
    }

    @PostMapping("/add")
    public String addHint(@RequestParam Long buildId, @ModelAttribute Hint hint) {
        hintService.saveHint(buildId, hint);
        return "redirect:/products/" + hint.getBuild().getProduct().getId();
    }

    @GetMapping("/edit/{hintId}")
    public String showEditForm(@PathVariable Long hintId, Model model) {
        model.addAttribute("hint", hintService.getHint(hintId));
        return "hint_edit";
    }

    @PostMapping("/edit")
    public String editHint(@ModelAttribute Hint hint) {
        hintService.updateHint(hint);
        return "redirect:/products/" + hintService.getHint(hint.getId()).getBuild().getProduct().getId();
    }

    @PostMapping("/delete/{hintId}")
    public String deleteHint(@PathVariable Long hintId) {
        Long productId = hintService.deleteHint(hintId);
        return "redirect:/products/" + productId;
    }
}
