package sk.ukf.pizzeria.dto.offer;

import sk.ukf.pizzeria.entity.PizzaSize;

public class SizeOptionDto {

    private Long id;
    private String name;
    private int diameterCm;

    public SizeOptionDto(Long id, String name, int diameterCm) {
        this.id = id;
        this.name = name;
        this.diameterCm = diameterCm;
    }

    public static SizeOptionDto from(PizzaSize size) {
        return new SizeOptionDto(size.getId(), size.getName(), size.getDiameterCm());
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

    public int getDiameterCm() {
        return diameterCm;
    }

    public void setDiameterCm(int diameterCm) {
        this.diameterCm = diameterCm;
    }
}
