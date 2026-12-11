package sk.ukf.pizzeria.enums;

public enum BaseType {

    TOMATO("Paradajkový základ"),
    CREAM("Smotanový základ");

    private final String label;

    BaseType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
