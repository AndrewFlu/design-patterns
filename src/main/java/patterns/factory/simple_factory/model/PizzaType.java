package patterns.factory.simple_factory.model;

public enum PizzaType {
    // Универсальные типы
    PEPPERONI("pepperoni", "Пепперони"),
    PESTO("pesto", "Песто"),
    CHEESE("cheese", "Сырная"),
    HAM_AND_CHEESE("hunAndCheese", "Ветчина и сыр"),

    // Йошкар-Ола
    PODCOGOL("podcogol", "Подкоголь"),

    // Казань
    CHACK_CHACK("chack-chack", "Чак-чак"),
    ;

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
