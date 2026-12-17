package sk.ukf.pizzeria.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.entity.Pizza;
import sk.ukf.pizzeria.entity.Tag;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.repository.PizzaRepository;
import sk.ukf.pizzeria.repository.TagRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class PizzaService {

    private final PizzaRepository pizzaRepository;
    private final TagRepository tagRepository;

    public PizzaService(PizzaRepository pizzaRepository, TagRepository tagRepository) {
        this.pizzaRepository = pizzaRepository;
        this.tagRepository = tagRepository;
    }

    public List<Pizza> searchOffer(String query, String tagSlug) {
        return pizzaRepository.searchOffer(normalize(query), normalize(tagSlug));
    }

    public Pizza getBySlug(String slug) {
        return pizzaRepository.findBySlugAndDeletedAtIsNull(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Pizza sa nenašla."));
    }

    public List<Tag> getAllTags() {
        return tagRepository.findByDeletedAtIsNullOrderByNameAsc();
    }

    private String normalize(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
