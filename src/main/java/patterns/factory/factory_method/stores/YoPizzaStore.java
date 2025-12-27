package patterns.factory.factory_method.stores;

import patterns.factory.factory_method.model.*;

import static patterns.factory.simple_factory.model.PizzaType.*;

public class YoPizzaStore extends AbstractPizzaStore {
    @Override
    public AbstractPizza createPizza(String type) {
        AbstractPizza pizza = null;

        if (type.equals(CHEESE.getType()))
            pizza = new YoCheesePizza();
        else if (type.equals(HAM_AND_CHEESE.getType()))
            pizza = new YoHamAndCheesePizza();
        else if (type.equals(PEPPERONI.getType()))
            pizza = new YoPepperoniPizza();
        else if (type.equals(PESTO.getType())) {
            pizza = new YoPestoPizza();
        } else if (type.equals(PODCOGOL.getType()))
            pizza = new YoPodcogolPizza();

        return pizza;
    }
}
