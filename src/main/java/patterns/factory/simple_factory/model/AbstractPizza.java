package patterns.factory.simple_factory.model;

public abstract class AbstractPizza {

    private static final String STEP_NAME_PATTERN = "Пицца [%s] %s%n";

    protected PizzaType pizzaType;

    public AbstractPizza(PizzaType pizzaType) {
        this.pizzaType = pizzaType;
    }

    public void prepare() {
        System.out.printf(STEP_NAME_PATTERN, pizzaType, "подготавливается");
    }

    public void bake() {
        System.out.printf(STEP_NAME_PATTERN, pizzaType, "выпекается");
    }

    public void cut() {
        System.out.printf(STEP_NAME_PATTERN, pizzaType, "нарезается");
    }

    public void box() {
        System.out.printf(STEP_NAME_PATTERN, pizzaType, "упаковывается");
    }

    @Override
    public String toString() {
        return pizzaType.toString();
    }
}
