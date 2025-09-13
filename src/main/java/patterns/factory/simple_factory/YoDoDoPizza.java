package patterns.factory.simple_factory;

import patterns.factory.simple_factory.factories.YoPizzaFactory;
import patterns.factory.simple_factory.model.PizzaType;

public class YoDoDoPizza {

    public static void main(String[] args) {

        YoPizzaFactory yoPizzaFactory = new YoPizzaFactory();
        PizzaStore yoDodoPizza = new PizzaStore(yoPizzaFactory);

        for (PizzaType pizzaType : PizzaType.values()) {
            try {
                yoDodoPizza.orderPizza(pizzaType.getType());
            } catch (Throwable e) {
                System.err.println(e.getMessage());
            }
        }
    }
}
