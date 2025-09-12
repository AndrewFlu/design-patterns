package patterns.factory.simple_factory.model;

public enum PizzaType {
    PEPPERONI("pepperoni"),
    PESTO("pesto"),
    FOUR_CHEESE("fourCheese");

    private final String type;
    private final String ruName;

    PizzaType(String type, String ruName) {
        this.type = type;
        this.ruName = ruName;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return ruName;
    }
}
