package sk.ukf.pizzeria.dto.offer;

import sk.ukf.pizzeria.entity.Tag;

public class TagRowDto {

    private Long id;
    private String name;
    private String slug;
    private boolean deleted;

    public TagRowDto(Long id, String name, String slug, boolean deleted) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.deleted = deleted;
    }

    public static TagRowDto from(Tag tag) {
        return new TagRowDto(tag.getId(), tag.getName(), tag.getSlug(), tag.isDeleted());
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

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
