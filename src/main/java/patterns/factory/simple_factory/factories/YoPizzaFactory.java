package patterns.factory.simple_factory.factories;

import patterns.factory.model.AbstractPizza;
import patterns.factory.model.PizzaType;
import patterns.factory.model.PodcogolPizza;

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
