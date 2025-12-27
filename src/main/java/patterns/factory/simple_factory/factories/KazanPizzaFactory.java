package patterns.factory.simple_factory.factories;

import patterns.factory.simple_factory.model.AbstractPizza;
import patterns.factory.simple_factory.model.ChackChackPizza;
import patterns.factory.simple_factory.model.PizzaType;

public class KazanPizzaFactory extends SimpleFactory {

    @Override
    public AbstractPizza createPizza(String type) {
        AbstractPizza pizza;
        if (type.equals(PizzaType.CHACK_CHACK.getType()))
            pizza = new ChackChackPizza();
        else
            pizza = super.createPizza(type);

        return pizza;
    }
}
