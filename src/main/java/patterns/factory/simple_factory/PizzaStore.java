package patterns.factory.simple_factory;

import patterns.factory.simple_factory.factories.SimpleFactory;
import patterns.factory.simple_factory.model.AbstractPizza;

public class PizzaStore {

    SimpleFactory factory;

    public PizzaStore(SimpleFactory factory) {
        this.factory = factory;
    }

    public AbstractPizza orderPizza(String type) {
        AbstractPizza pizza = factory.createPizza(type);
        if (pizza == null) {
            throw new IllegalArgumentException(String.format("Пицерия [%s] не делает пиццу [%s]", factory.getClass().getSimpleName(), type));
        }

        // приготовление, нарезка, упаковка пиццы
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }
}
