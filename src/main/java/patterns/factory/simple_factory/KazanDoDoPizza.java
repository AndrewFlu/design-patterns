package patterns.factory.simple_factory;

import patterns.factory.simple_factory.factories.KazanPizzaFactory;
import patterns.factory.simple_factory.model.PizzaType;

public class KazanDoDoPizza {

    public static void main(String[] args) {

        KazanPizzaFactory kazanPizzaFactory = new KazanPizzaFactory();
        PizzaStore kazanDodoPizza = new PizzaStore(kazanPizzaFactory);

        for (PizzaType pizzaType : PizzaType.values()) {
            try {
                kazanDodoPizza.orderPizza(pizzaType.getType());
            } catch (Throwable e) {
                System.err.println(e.getMessage());
            }
        }
    }
}
