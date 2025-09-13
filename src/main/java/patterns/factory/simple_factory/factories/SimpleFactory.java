package patterns.factory.simple_factory.factories;

import patterns.factory.simple_factory.model.*;

import static patterns.factory.simple_factory.model.PizzaType.*;
import static patterns.factory.simple_factory.model.PizzaType.HAM_AND_CHEESE;

public class SimpleFactory {

    public AbstractPizza createPizza(String type) {
        AbstractPizza pizza = null;

        // инициализация экземпляра нужного типа
        if (type.equals(PEPPERONI.getType()))
            pizza = new PepperoniPizza();
        else if (type.equals(CHEESE.getType()))
            pizza = new CheesePizza();
        else if (type.equals(PESTO.getType()))
            pizza = new PestoPizza();
        else if (type.equals(HAM_AND_CHEESE.getType()))
            pizza = new HamAndCheesePizza();

        return pizza;
    }
}
