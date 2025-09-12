package patterns.factory.simple_factory.model;

public abstract class AbstractPizza {

    private final String stepNamePattern = "Пицца [" + getClass().getSimpleName() + "] %s%n";

    public void prepare() {
        System.out.printf((stepNamePattern), "подготавливается");
    }

    public void bake() {
        System.out.printf((stepNamePattern), "выпекается");
    }

    public void cut() {
        System.out.printf((stepNamePattern), "нарезается");
    }

    public void box() {
        System.out.printf((stepNamePattern), "упаковывается");
    }
}
