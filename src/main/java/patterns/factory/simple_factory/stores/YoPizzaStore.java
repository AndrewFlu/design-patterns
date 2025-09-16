package patterns.factory.simple_factory.stores;

import patterns.factory.simple_factory.factories.YoPizzaFactory;
import patterns.factory.simple_factory.model.AbstractPizza;

public class YoPizzaStore extends PizzaStore {

    @Override
    public AbstractPizza createPizza(String type) {
        return new YoPizzaFactory().createPizza(type);
    }
}
