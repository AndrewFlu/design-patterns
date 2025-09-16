package patterns.factory.factory_method.stores;

import patterns.factory.factory_method.model.*;

import static patterns.factory.simple_factory.model.PizzaType.*;

public class KazanPizzaStore extends AbstractPizzaStore {

    @Override
    public AbstractPizza createPizza(String type) {
        AbstractPizza pizza = null;

        if (type.equals(CHEESE.getType()))
            pizza = new KazanCheesePizza();
        else if (type.equals(HAM_AND_CHEESE.getType()))
            pizza = new KazanHamAndCheesePizza();
        else if (type.equals(PEPPERONI.getType()))
            pizza = new KazanPepperoniPizza();
        else if (type.equals(PESTO.getType())) {
            pizza = new KazanPestoPizza();
        } else if (type.equals(CHACK_CHACK.getType()))
            pizza = new KazanChackChackPizza();

        return pizza;
    }
}
