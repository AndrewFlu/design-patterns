package patterns.factory.simple_factory.model;

public enum PizzaType {
    PEPPERONI("pepperoni"),
    PESTO("pesto"),
    FOUR_CHEESE("fourCheese");

    private final String type;

    public String getType() {
        return type;
    }

    PizzaType(String type) {
        this.type = type;
    }
}
