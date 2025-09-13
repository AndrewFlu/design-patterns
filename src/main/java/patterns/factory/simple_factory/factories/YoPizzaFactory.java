package patterns.factory.simple_factory.factories;

import patterns.factory.simple_factory.model.*;

public class YoPizzaFactory extends SimpleFactory {

    @Override
    public AbstractPizza createPizza(String type) {
        AbstractPizza pizza;
        if (type.equals(PizzaType.PODCOGOL.getType()))
            pizza = new PodcogolPizza();
        else
            pizza = super.createPizza(type);

        return pizza;
    }
}
