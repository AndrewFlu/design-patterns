package patterns.factory.simple_factory;

import patterns.factory.simple_factory.model.PizzaType;
import patterns.factory.simple_factory.stores.KazanPizzaStore;
import patterns.factory.simple_factory.stores.PizzaStore;

public class KazanDoDoPizza {

    public static void main(String[] args) {

        PizzaStore kazanDodoPizza = new KazanPizzaStore();

        for (PizzaType pizzaType : PizzaType.values()) {
            try {
                kazanDodoPizza.orderPizza(pizzaType.getType());
            } catch (Throwable e) {
                System.err.println(e.getMessage());
            }
        }
    }
}
