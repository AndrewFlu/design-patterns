package patterns.factory.simple_factory;

import patterns.factory.simple_factory.model.*;

import static patterns.factory.simple_factory.model.PizzaType.*;

public class PizzaStore {

    public AbstractPizza orderPizza(String type) {
        AbstractPizza pizza = null;

        // инициализация экземпляра нужного типа
        if (type.equals(PEPPERONI.getType()))
            pizza = new PepperoniPizza();
        else if (type.equals(FOUR_CHEESE.getType()))
            pizza = new FourCheezePizza();
        else if (type.equals(PESTO.getType()))
            pizza = new PestoPizza();

        // приготовление, нарезка, упаковка пиццы
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }
}
