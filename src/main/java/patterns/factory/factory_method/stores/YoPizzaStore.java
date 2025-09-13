package patterns.factory.factory_method.stores;

import patterns.factory.model.AbstractPizza;
import patterns.factory.simple_factory.factories.YoPizzaFactory;

public class YoPizzaStore extends PizzaStore {

    @Override
    public AbstractPizza createPizza(String type) {
        return new YoPizzaFactory().createPizza(type);
    }
}
