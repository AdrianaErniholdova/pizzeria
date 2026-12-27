package sk.ukf.pizzeria.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import sk.ukf.pizzeria.dto.offer.TagForm;
import sk.ukf.pizzeria.exception.FormFieldException;
import sk.ukf.pizzeria.service.TagService;

@Controller
@RequestMapping("/cook/tags")
public class CookTagController {

    private final TagService tagService;

    public CookTagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public String showTags(Model model) {
        model.addAttribute("tagForm", new TagForm());
        fillPage(model);
        return "cook/tags/index";
    }

    @GetMapping("/{tagId}/edit")
    public String showEditForm(@PathVariable Long tagId, Model model) {
        model.addAttribute("tagForm", tagService.findForm(tagId));
        fillPage(model);
        return "cook/tags/index";
    }

    @PostMapping
    public String createTag(@Valid @ModelAttribute("tagForm") TagForm form,
                            BindingResult bindingResult,
                            Model model,
                            RedirectAttributes redirectAttributes) {

        if (!bindingResult.hasErrors()) {
            try {
                tagService.create(form);
                redirectAttributes.addFlashAttribute("adminSuccess", "Štítok bol pridaný.");
                return "redirect:/cook/tags";
            } catch (FormFieldException e) {
                bindingResult.rejectValue(e.getField(), "tag.invalid", e.getMessage());
            }
        }

        fillPage(model);
        return "cook/tags/index";
    }

    @PostMapping("/{tagId}")
    public String updateTag(@PathVariable Long tagId,
                            @Valid @ModelAttribute("tagForm") TagForm form,
                            BindingResult bindingResult,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        form.setId(tagId);

        if (!bindingResult.hasErrors()) {
            try {
                tagService.update(tagId, form);
                redirectAttributes.addFlashAttribute("adminSuccess", "Štítok bol upravený.");
                return "redirect:/cook/tags";
            } catch (FormFieldException e) {
                bindingResult.rejectValue(e.getField(), "tag.invalid", e.getMessage());
            }
        }

        fillPage(model);
        return "cook/tags/index";
    }

    @PostMapping("/{tagId}/delete")
    public String deleteTag(@PathVariable Long tagId, RedirectAttributes redirectAttributes) {
        tagService.delete(tagId);

        redirectAttributes.addFlashAttribute("adminSuccess", "Štítok bol vyradený.");
        return "redirect:/cook/tags";
    }

    @PostMapping("/{tagId}/restore")
    public String restoreTag(@PathVariable Long tagId, RedirectAttributes redirectAttributes) {
        tagService.restore(tagId);

        redirectAttributes.addFlashAttribute("adminSuccess", "Štítok bol znova zaradený.");
        return "redirect:/cook/tags";
    }

    private void fillPage(Model model) {
        model.addAttribute("tags", tagService.findActive());
        model.addAttribute("retiredTags", tagService.findRetired());
    }
}
