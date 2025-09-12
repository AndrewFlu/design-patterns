package patterns.factory.simple_factory;

import patterns.factory.simple_factory.model.PizzaType;

public class DoDoPizza {

    public static void main(String[] args) {
        PizzaStore dodoPizzaYo = new PizzaStore();

        for (PizzaType pizzaType : PizzaType.values()) {
            dodoPizzaYo.orderPizza(pizzaType.getType());
        }
    }
}
