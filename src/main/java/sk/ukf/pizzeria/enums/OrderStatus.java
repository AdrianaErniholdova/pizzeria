package sk.ukf.pizzeria.enums;

public enum OrderStatus {

    NEW("Nová"),
    IN_PREPARATION("V príprave"),
    READY("Pripravená"),
    OUT_FOR_DELIVERY("Na rozvoze"),
    DELIVERED("Doručená"),
    CANCELLED("Zrušená");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
