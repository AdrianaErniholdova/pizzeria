package sk.ukf.pizzeria.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.dto.offer.TagForm;
import sk.ukf.pizzeria.dto.offer.TagRowDto;
import sk.ukf.pizzeria.entity.Tag;
import sk.ukf.pizzeria.exception.FormFieldException;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.repository.TagRepository;
import sk.ukf.pizzeria.util.SlugUtil;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    @PreAuthorize("hasRole('COOK')")
    public List<TagRowDto> findActive() {
        return tagRepository.findByDeletedAtIsNullOrderByNameAsc().stream()
                .map(TagRowDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('COOK')")
    public List<TagRowDto> findRetired() {
        return tagRepository.findByDeletedAtIsNotNullOrderByNameAsc().stream()
                .map(TagRowDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('COOK')")
    public TagForm findForm(Long tagId) {
        Tag tag = findActiveTag(tagId);

        TagForm form = new TagForm();
        form.setId(tag.getId());
        form.setName(tag.getName());

        return form;
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void create(TagForm form) {
        if (tagRepository.existsByNameIgnoreCase(form.getName().trim())) {
            throw new FormFieldException("name", "Štítok s týmto názvom už existuje (aj vyradený).");
        }

        Tag tag = new Tag();
        tag.setName(form.getName().trim());
        tag.setSlug(SlugUtil.uniqueSlug(form.getName(), tagRepository::existsBySlug));
        tagRepository.save(tag);
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void update(Long tagId, TagForm form) {
        Tag tag = findActiveTag(tagId);

        if (tagRepository.existsByNameIgnoreCaseAndIdNot(form.getName().trim(), tagId)) {
            throw new FormFieldException("name", "Štítok s týmto názvom už existuje (aj vyradený).");
        }

        tag.setName(form.getName().trim());
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void delete(Long tagId) {
        findActiveTag(tagId).softDelete();
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void restore(Long tagId) {
        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Štítok neexistuje."));

        tag.restore();
    }

    private Tag findActiveTag(Long tagId) {
        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Štítok neexistuje."));

        if (tag.isDeleted()) {
            throw new ResourceNotFoundException("Štítok neexistuje.");
        }

        return tag;
    }
}
