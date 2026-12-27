package sk.ukf.pizzeria.dto.offer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TagForm {

    private Long id;

    @NotBlank(message = "Názov je povinný.")
    @Size(max = 128, message = "Názov môže mať najviac 128 znakov.")
    private String name;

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
}