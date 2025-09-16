package patterns.factory.factory_method.stores;

import patterns.factory.simple_factory.model.AbstractPizza;
import patterns.factory.simple_factory.factories.KazanPizzaFactory;

public class KazanPizzaStore extends PizzaStore {

    @Override
    public AbstractPizza createPizza(String type) {
        return new KazanPizzaFactory().createPizza(type);
    }
}
