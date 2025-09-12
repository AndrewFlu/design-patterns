package patterns.factory.simple_factory;

import patterns.factory.simple_factory.model.AbstractPizza;

public class PizzaStore {

    public AbstractPizza orderPizza(String type) {
        AbstractPizza pizza = SimpleFactory.createPizza(type);

        // приготовление, нарезка, упаковка пиццы
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }
}
