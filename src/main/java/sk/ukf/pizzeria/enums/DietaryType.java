package sk.ukf.pizzeria.enums;

public enum DietaryType {

    VEGAN("Vegánska"),
    VEGETARIAN("Vegetariánska"),
    REGULAR("Bežná");

    private final String label;

    DietaryType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
