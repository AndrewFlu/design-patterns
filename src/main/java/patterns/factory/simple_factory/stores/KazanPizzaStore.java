package patterns.factory.simple_factory.stores;

import patterns.factory.simple_factory.factories.KazanPizzaFactory;
import patterns.factory.simple_factory.model.AbstractPizza;

public class KazanPizzaStore extends PizzaStore {

    @Override
    public AbstractPizza createPizza(String type) {
        return new KazanPizzaFactory().createPizza(type);
    }
}
