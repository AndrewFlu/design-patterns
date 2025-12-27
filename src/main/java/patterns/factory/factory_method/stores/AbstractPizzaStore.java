package patterns.factory.factory_method.stores;

import patterns.factory.factory_method.model.AbstractPizza;

public abstract class AbstractPizzaStore {

    public abstract AbstractPizza createPizza(String type); // "фабричный" метод стал абстракным методом PizzaStore

    public final AbstractPizza orderPizza(String type) {
        AbstractPizza pizza = createPizza(type); // метод createPizza снова принадлежит PizzaStore
        if (pizza == null) {
            throw new IllegalArgumentException(String.format("Пицерия [%s] не делает пиццу [%s]", getClass().getSimpleName(), type));
        }

        // приготовление, нарезка, упаковка пиццы
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }
}
