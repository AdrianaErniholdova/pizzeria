package sk.ukf.pizzeria.dto.offer;

import sk.ukf.pizzeria.entity.Pizza;
import sk.ukf.pizzeria.entity.Tag;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

public class PizzaRowDto {

    private Long id;
    private String name;
    private String slug;
    private String imageUrl;
    private BigDecimal minPrice;
    private int sizesCount;
    private List<String> tagNames;
    private boolean deleted;

    public PizzaRowDto(Long id, String name, String slug, String imageUrl, BigDecimal minPrice,
                       int sizesCount, List<String> tagNames, boolean deleted) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.imageUrl = imageUrl;
        this.minPrice = minPrice;
        this.sizesCount = sizesCount;
        this.tagNames = tagNames;
        this.deleted = deleted;
    }

    public static PizzaRowDto from(Pizza pizza) {
        List<String> tagNames = pizza.getTags().stream()
                .filter(tag -> !tag.isDeleted())
                .map(Tag::getName)
                .sorted(Comparator.naturalOrder())
                .toList();

        return new PizzaRowDto(
                pizza.getId(),
                pizza.getName(),
                pizza.getSlug(),
                pizza.getImageUrl(),
                pizza.getMinPrice(),
                pizza.getActiveVariants().size(),
                tagNames,
                pizza.isDeleted());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public BigDecimal getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(BigDecimal minPrice) {
        this.minPrice = minPrice;
    }

    public int getSizesCount() {
        return sizesCount;
    }

    public void setSizesCount(int sizesCount) {
        this.sizesCount = sizesCount;
    }

    public List<String> getTagNames() {
        return tagNames;
    }

    public void setTagNames(List<String> tagNames) {
        this.tagNames = tagNames;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
