package patterns.factory.simple_factory;

import patterns.factory.simple_factory.model.*;

import static patterns.factory.simple_factory.model.PizzaType.*;

public class PizzaStore {

    public AbstractPizza orderPizza(String type) {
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

        // приготовление, нарезка, упаковка пиццы
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }
}
