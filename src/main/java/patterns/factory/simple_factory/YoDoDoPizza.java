package patterns.factory.simple_factory;

import patterns.factory.simple_factory.model.PizzaType;
import patterns.factory.simple_factory.stores.PizzaStore;
import patterns.factory.simple_factory.stores.YoPizzaStore;

public class YoDoDoPizza {

    public static void main(String[] args) {

        PizzaStore yoDodoPizza = new YoPizzaStore();

        for (PizzaType pizzaType : PizzaType.values()) {
            try {
                yoDodoPizza.orderPizza(pizzaType.getType());
            } catch (Throwable e) {
                System.err.println(e.getMessage());
            }
        }
    }
}
